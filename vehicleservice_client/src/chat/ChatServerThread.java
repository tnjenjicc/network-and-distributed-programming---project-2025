package chat;

import java.io.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

import util.ConfigLoader;
import util.LoggerConfig;

public class ChatServerThread extends Thread {
    
    private static final String CHATS_DIR = ConfigLoader.getProperty("CHAT");
    private static final String GROUPS_DIR = ConfigLoader.getProperty("CHAT") + File.separator + "groups";
    
    private static final Map<String, Set<String>> groupMembers = new ConcurrentHashMap<>();
    
    private BufferedReader br;
    private PrintWriter pw;
    private SSLSocket socket;

    private static final Logger logger = LoggerConfig.getLogger(ChatServerThread.class);

    public ChatServerThread(SSLSocket socket) {
        super();
        this.socket = socket;
        try {
            this.br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())), true);
            
            File groupsDir = new File(GROUPS_DIR);
            if (!groupsDir.exists()) {
                groupsDir.mkdirs();
            }
        } catch (IOException e) {
            logger.log(Level.WARNING, "Error initializing communication: " + e.getMessage(), e);
        }
    }

    @Override
    public void run() {
        String input = "";
        
        while (!input.equals("END")) {
            try {
                input = br.readLine();
                if (input == null) {
                    break;
                }
                
                switch (input) {
                    case "SEND":
                        handlePrivateMessage();
                        break;
                    case "GET":
                        handleGetPrivateMessages();
                        break;
                    case "JOIN_GROUP":
                        handleJoinGroup();
                        break;
                    case "LEAVE_GROUP":
                        handleLeaveGroup();
                        break;
                    case "SEND_MULTICAST":
                        handleMulticastMessage();
                        break;
                    case "GET_MULTICAST":
                        handleGetMulticastMessages();
                        break;
                    case "SEND_TO_SERVICER":
                        handleServicerMessage();
                        break;
                    case "GET_SERVICER_MESSAGES":
                        handleGetServicerMessages();
                        break;
                    case "SEND_SERVICER_REPLY":
                        handleServicerReply();
                        break;
                    case "SEND_SERVICER_RESPONSE":
                        handleServicerResponseToClient();
                        break;
                    case "GET_CLIENT_MESSAGES":
                        handleGetClientMessages();
                        break;
                    case "END":
                        pw.println("OK");
                        break;
                }
                
            } catch (Exception e) {
                logger.log(Level.WARNING, e.fillInStackTrace().toString());
            }
        }
        
        try {
            br.close();
            pw.close();
            socket.close();
        } catch (IOException e) {
            logger.log(Level.WARNING, e.fillInStackTrace().toString());
        }
    }

    private void handlePrivateMessage() {
        try {
            String receiver = br.readLine();
            String message = br.readLine();
            String[] partsMessage = message.split("::");
            String sender = partsMessage[0];

            File folder = new File(CHATS_DIR);
            File[] files = folder.listFiles();
            boolean written = false;

            if (files != null) {
                for (File f : files) {
                    String name = f.getName();
                    
                    
                    if (!f.isFile()) {
                        continue;
                    }
                    
                    int dotIndex = name.lastIndexOf(".");
                    
                    if (dotIndex == -1) {
                        continue; 
                    }
                    
                    String[] members = name.substring(0, dotIndex).split("_");
                    logger.info("Members array: " + Arrays.toString(members));
                    
                    if (members.length != 2) {
                        continue; 
                    }

                    if ((receiver.equals(members[0]) && sender.equals(members[1])) || 
                        (receiver.equals(members[1]) && sender.equals(members[0]))) {
                        
                        PrintWriter out = new PrintWriter(new FileWriter(f, true));
                        written = true;
                        out.println(message);
                        out.flush();
                        out.close();
                        break;
                    }
                }
            }

            if (!written) {
                File file = new File(CHATS_DIR + File.separator + sender + "_" + receiver + ".txt");
                file.createNewFile();
                PrintWriter out = new PrintWriter(file);
                out.println(message);
                out.flush();
                out.close();
            }
            pw.println("OK");
        } catch (Exception e) {
            logger.log(Level.WARNING, "Error processing private message: " + e.getMessage(), e);
            e.printStackTrace(); 
        }
    }

    private void handleGetPrivateMessages() {
        try {
            String receiver = br.readLine();
            String sender = br.readLine();

            File folder = new File(CHATS_DIR);
            File[] files = folder.listFiles();
            String response = "";

            if (files != null) {
                for (File f : files) {
                    synchronized (f) {
                        String name = f.getName();
                        
                        int dotIndex = name.lastIndexOf(".");
                        if (dotIndex == -1) {
                            continue; 
                        }
                        
                        String[] members = name.substring(0, dotIndex).split("_");
                        
                        if (members.length != 2) {
                            continue; 
                        }

                        if ((receiver.equals(members[0]) && sender.equals(members[1])) || 
                            (receiver.equals(members[1]) && sender.equals(members[0]))) {

                            BufferedReader in = new BufferedReader(new FileReader(f));
                            String line = "";

                            while ((line = in.readLine()) != null) {
                                response += line + "###";
                            }
                            in.close();
                            break;
                        }
                    }
                }
            }
            pw.println(response);

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error getting private messages: " + e.getMessage(), e);
        }
    }

    private void handleJoinGroup() {
        try {
            String groupName = br.readLine();
            String username = br.readLine();

            synchronized (groupMembers) {
                groupMembers.computeIfAbsent(groupName, k -> Collections.synchronizedSet(new HashSet<>()))
                           .add(username);
            }

            File groupFile = new File(GROUPS_DIR + File.separator + groupName + ".txt");
            if (!groupFile.exists()) {
                groupFile.createNewFile();
            }

            logger.info("Client " + username + " joined group " + groupName);
            pw.println("OK");

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error joining group: " + e.getMessage(), e);
        }
    }

    private void handleLeaveGroup() {
        try {
            String groupName = br.readLine();
            String username = br.readLine();

            synchronized (groupMembers) {
                Set<String> members = groupMembers.get(groupName);
                if (members != null) {
                    members.remove(username);
                    if (members.isEmpty()) {
                        groupMembers.remove(groupName);
                    }
                }
            }
            logger.info("Client " + username + " has left the group " + groupName);
            pw.println("OK");

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error leaving group: " + e.getMessage(), e);
        }
    }

    private void handleMulticastMessage() {
        try {
            String groupName = br.readLine();
            String message = br.readLine();

            File groupFile = new File(GROUPS_DIR + File.separator + groupName + ".txt");
            
            synchronized (groupFile) {
                PrintWriter out = new PrintWriter(new FileWriter(groupFile, true));
                out.println(message);
                out.flush();
                out.close();
            }

            pw.println("OK");

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error processing multicast message: " + e.getMessage(), e);
        }
    }

    private void handleGetMulticastMessages() {
        try {
            String groupName = br.readLine();
            String username = br.readLine();

            File groupFile = new File(GROUPS_DIR + File.separator + groupName + ".txt");
            String messages = "";
            String usersList = "";

            if (groupFile.exists()) {
                synchronized (groupFile) {
                    BufferedReader in = new BufferedReader(new FileReader(groupFile));
                    String line;
                    while ((line = in.readLine()) != null) {
                        messages += line + "###";
                    }
                    in.close();
                }
            }

            synchronized (groupMembers) {
                Set<String> members = groupMembers.get(groupName);
                if (members != null) {
                    usersList = String.join(",", members);
                }
            }

            pw.println(messages);
            pw.println(usersList);

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error getting multicast messages: " + e.getMessage(), e);
        }
    }

    private void handleServicerMessage() {
        try {
            String sender = br.readLine();
            String message = br.readLine();

            File servicerFile = new File(CHATS_DIR + File.separator + "servicer_" + sender + ".txt");
            
            synchronized (servicerFile) {
                PrintWriter out = new PrintWriter(new FileWriter(servicerFile, true));
                out.println(sender + "::" + message);
                out.flush();
                out.close();
            }

            pw.println("OK");

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error processing servicer message: " + e.getMessage(), e);
        }
    }

    private void handleGetServicerMessages() {
        try {
            String username = br.readLine();

            File servicerFile = new File(CHATS_DIR + File.separator + "servicer_" + username + ".txt");
            String response = "";

            if (servicerFile.exists()) {
                synchronized (servicerFile) {
                    BufferedReader in = new BufferedReader(new FileReader(servicerFile));
                    String line;
                    while ((line = in.readLine()) != null) {
                        response += line + "###";
                    }
                    in.close();
                }
            }

            pw.println(response);

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error getting servicer messages: " + e.getMessage(), e);
        }
    }
    
    private void handleServicerReply() {
        try {
            String clientUsername = br.readLine();
            String message = br.readLine();
            String servicerMessage = "SERVISER::" + message;

            File servicerFile = new File(CHATS_DIR + File.separator + "servicer_" + clientUsername + ".txt");
            
            synchronized (servicerFile) {
                PrintWriter out = new PrintWriter(new FileWriter(servicerFile, true));
                out.println(servicerMessage);
                out.flush();
                out.close();
            }

            pw.println("OK");

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error processing servicer reply: " + e.getMessage(), e);
        }
    }
    
    

    private void handleServicerResponseToClient() {
    	try {
    		String clientUsername = br.readLine();
    		String message = br.readLine();
        
    		File servicerFile = new File(CHATS_DIR + File.separator + "servicer_" + clientUsername + ".txt");
        
    		synchronized (servicerFile) {
    			PrintWriter out = new PrintWriter(new FileWriter(servicerFile, true));
    			out.println(message); 
    			out.flush();
    			out.close();
    		}

    		pw.println("OK");

    	} catch (Exception e) {
    		logger.log(Level.WARNING, "Error processing servicer response: " + e.getMessage(), e);
    	}
    }

    private void handleGetClientMessages() {
    	try {
    		String clientUsername = br.readLine();

    		File servicerFile = new File(CHATS_DIR + File.separator + "servicer_" + clientUsername + ".txt");
    		String response = "";

    		if (servicerFile.exists()) {
    			synchronized (servicerFile) {
    				BufferedReader in = new BufferedReader(new FileReader(servicerFile));
    				String line;
    				while ((line = in.readLine()) != null) {
    					response += line + "###";
    				}
    				in.close();
    			}
    		}

    		pw.println(response);

    	} catch (Exception e) {
    		logger.log(Level.WARNING, "Error getting client messages: " + e.getMessage(), e);
    	}
    }
    
}