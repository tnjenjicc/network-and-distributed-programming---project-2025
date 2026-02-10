package rest.api;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import rest.model.Mail;
import rest.util.LoggerConfig;
import rest.util.MailConfigLoader;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.activation.DataHandler;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;

@Path("/mail")
public class MailApi {
	
	private static String username = "";
	private static String password = "";

    private static final Logger logger = LoggerConfig.getLogger(MailApi.class);

	@POST
	@Path("/send")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public static Response sendMail(Mail model) throws FileNotFoundException, IOException {

		Properties props = MailConfigLoader.getAllProperties();
		
		username = MailConfigLoader.getProperty("username");
		password = MailConfigLoader.getProperty("password");
		username = username.trim();
		password = password.trim();

		Session session = Session.getDefaultInstance(props, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(username, password);
			}
		});

		try {
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(username));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(model.getTo()));
			message.setSubject(model.getTitle());

			byte[] zipBytes = model.getZipBytes();

			MimeBodyPart messageBodyPart = new MimeBodyPart();
			ByteArrayDataSource source = new ByteArrayDataSource(zipBytes, "application/zip");
			messageBodyPart.setDataHandler(new DataHandler(source));
			messageBodyPart.setFileName("attachment.zip");

			MimeMultipart multipart = new MimeMultipart();
			multipart.addBodyPart(messageBodyPart);
			message.setContent(multipart);

			Transport.send(message);
			return Response.status(200).entity("OK").build();



		} catch (MessagingException ex) {
			logger.log(Level.WARNING, "Error sending email: " + ex.getMessage());
			return Response.status(500).entity("NOK").build();
		}
	}
}

