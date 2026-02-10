package services;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import model.VehiclePart;
import util.LoggerConfig;

public class PartsService {
	
	private static final String LINKS = "."+ File.separator + "resources" + File.separator + "links.txt";

    public static List<VehiclePart> parts = new ArrayList<>();
    private static Logger logger = LoggerConfig.getLogger(PartsService.class);

    public static void loadPartsFromLinksFile() {
        loadPartsFromLinksFile(LINKS);
    }


    public static void loadPartsFromLinksFile(String fileName) {
        List<String> links = readLinksFromFile(fileName);
        if (links.isEmpty()) {
            logger.warning("No link found in file: " + fileName);
            return;
        }

        logger.info("Loaded " + links.size() + " links from file: " + fileName);
        
        parts.clear();
        
        for (int i = 0; i < links.size(); i++) {
            String url = links.get(i);
            logger.info("Processing link " + (i + 1) + "/" + links.size() + ": " + url);
            
            try {
                loadPartsFromSingleLink(url);
                Thread.sleep(1500);
            } catch (InterruptedException e) {
            	logger.warning("Interruption while processing link: " + url);
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        logger.info("Loading completed. Total parts: " + parts.size());
    }

    private static List<String> readLinksFromFile(String fileName) {
        List<String> links = new ArrayList<>();
        
        try {
            if (Files.exists(Paths.get(fileName))) {
                links = Files.readAllLines(Paths.get(fileName));
            } else {
                try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        line = line.trim();
                        if (!line.isEmpty() && !line.startsWith("#")) {
                            links.add(line);
                        }
                    }
                }
            }
            
            links.removeIf(link -> link.trim().isEmpty() || link.trim().startsWith("#"));
            
        } catch (IOException e) {
        	logger.severe("Error reading file " + fileName + ": " + e.getMessage());
        }
        
        return links;
    }


    private static void loadPartsFromSingleLink(String url) {
        try {
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/113.0.0.0 Safari/537.36")
                    .header("Accept-Language", "en-US,en;q=0.9")
                    .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8")
                    .referrer("https://www.google.com")
                    .timeout(10000)
                    .followRedirects(true)
                    .get();

            boolean partFound = false;

            Elements jsonLdElements = doc.select("script[type=application/ld+json]");
            for (Element jsonElement : jsonLdElements) {
                String jsonContent = jsonElement.html();
                if (jsonContent.contains("\"@type\": \"Product\"")) {
                    VehiclePart part = parseFromJsonLd(jsonContent, url);
                    if (part != null) {
                        parts.add(part);
                        logger.info("Dodao dio iz JSON-LD: " + part.getName() + " sa " + url);
                        partFound = true;
                        break;
                    }
                }
            }

            if (!partFound) {
                VehiclePart part = parseFromHtml(doc, url);
                if (part != null) {
                    parts.add(part);
                    logger.info("Dodao dio iz HTML-a: " + part.getName() + " sa " + url);
                }
            }

        } catch (IOException e) {
            logger.severe("Greška prilikom učitavanja sa " + url + ": " + e.getMessage());
        }
    }


    public static void loadPartsFromLink() {
        String hardcodedUrl = "https://www.pkwteile.de/ridex/7999194";
        loadPartsFromSingleLink(hardcodedUrl);
    }

    private static VehiclePart parseFromJsonLd(String jsonContent, String sourceUrl) {
        try {
            String name = extractValue(jsonContent, "\"name\"\\s*:\\s*\"([^\"]+)\"");
            String mpn = extractValue(jsonContent, "\"mpn\"\\s*:\\s*\"([^\"]+)\"");
            String manufacturer = extractValue(jsonContent, "\"manufacturer\"\\s*:\\s*\"([^\"]+)\"");
            String price = extractValue(jsonContent, "\"price\"\\s*:\\s*\"([^\"]+)\"");
            String description = extractValue(jsonContent, "\"description\"\\s*:\\s*\"([^\"]+)\"");
            String image = extractValue(jsonContent, "\"image\"\\s*:\\s*\"([^\"]+)\"");

            if (name != null && price != null) {
                double priceValue = Double.parseDouble(price);
                String partNumber = mpn != null ? mpn : "PART" + (parts.size() + 1);
                VehiclePart part = new VehiclePart(partNumber, name, manufacturer, priceValue, description, image);
                return part;
            }
        } catch (Exception e) {
            logger.warning("Greška pri parsiranju JSON-LD sa " + sourceUrl + ": " + e.getMessage());
        }
        return null;
    }

    private static VehiclePart parseFromHtml(Document doc, String sourceUrl) {
        try {
            String name = "";
            String partNumber = "";
            String manufacturer = "";
            double price = 0.0;
            String description = "";
            String imageUrl = "";

            Element titleElement = doc.selectFirst("h1");
            if (titleElement != null) {
                name = titleElement.text().trim();
            }

            Elements mpnElements = doc.select("[data-mpn], [data-part-number]");
            if (!mpnElements.isEmpty()) {
                partNumber = mpnElements.first().attr("data-mpn");
                if (partNumber.isEmpty()) {
                    partNumber = mpnElements.first().attr("data-part-number");
                }
            }
            
            Elements manufacturerElements = doc.select(
                    ".manufacturer, .brand, [data-manufacturer], [data-brand], " +
                    ".product-manufacturer, .product-brand, " +
                    "span:contains(Hersteller), span:contains(Marke), " +
                    "td:contains(Hersteller) + td, td:contains(Marke) + td, " +
                    ".attribute-manufacturer, .spec-manufacturer"
                );
            
            for (Element elem : manufacturerElements) {
                String text = elem.text().trim();
                if (!text.isEmpty() && !text.toLowerCase().contains("hersteller") && !text.toLowerCase().contains("marke")) {
                    manufacturer = text;
                    break;
                }
            }

            
            Elements priceElements = doc.select(".price, [data-price], .cost");
            for (Element priceElement : priceElements) {
                String priceText = priceElement.text();
                String cleanPrice = priceText.replaceAll("[^\\d,.]", "").replace(",", ".");
                if (!cleanPrice.isEmpty()) {
                    try {
                        price = Double.parseDouble(cleanPrice);
                        break;
                    } catch (NumberFormatException e) {
                    }
                }
            }
            
            if (manufacturer.isEmpty()) {
                Elements breadcrumbElements = doc.select(".breadcrumb a, .breadcrumbs a");
                for (Element elem : breadcrumbElements) {
                    String href = elem.attr("href");
                    if (href.contains("/brand/") || href.contains("/manufacturer/")) {
                        manufacturer = elem.text().trim();
                        break;
                    }
                }
            }
            
            if (manufacturer.isEmpty()) {
                String[] urlParts = sourceUrl.split("/");
                for (String part : urlParts) {
                    if (part.length() > 2 && !part.matches("\\d+") && 
                        !part.equals("www.pkwteile.de") && !part.equals("https:") && 
                        !part.equals("") && !part.equals("ridex")) {
                        if (!part.equals("pkwteile") && !part.equals("de")) {
                            manufacturer = part.toUpperCase();
                            break;
                        }
                    }
                }
            }

            Elements descriptionElements = doc.select(
                ".description, .product-description, .item-description, " +
                "[data-description], .product-details, .details, " +
                ".product-info p, .product-content p, " +
                "div:contains(Beschreibung), div:contains(Details), " +
                ".spec-description, .attribute-description, " +
                ".product-summary, .summary"
            );
            
            for (Element elem : descriptionElements) {
                String text = elem.text().trim();
                if (!text.isEmpty() && text.length() > 10) {
                    description = text;
                    break;
                }
            }
            
            if (description.isEmpty()) {
                Elements tableRows = doc.select("table tr");
                for (Element row : tableRows) {
                    Elements cells = row.select("td");
                    if (cells.size() >= 2) {
                        String label = cells.get(0).text().toLowerCase();
                        if (label.contains("beschreibung") || label.contains("details") || 
                            label.contains("description") || label.contains("info")) {
                            description = cells.get(1).text().trim();
                            break;
                        }
                    }
                }
            }


            Elements imgElements = doc.select("img[src*=media], img[data-src*=media]");
            if (!imgElements.isEmpty()) {
                Element img = imgElements.first();
                imageUrl = img.attr("src");
                if (imageUrl.isEmpty()) {
                    imageUrl = img.attr("data-src");
                }
            }

            if (partNumber.isEmpty()) {
                partNumber = "PART" + (parts.size() + 1);
            }

            if (!name.isEmpty() && price > 0) {
                return new VehiclePart(partNumber, name, manufacturer, price, description, imageUrl);
            }

        } catch (Exception e) {
        	logger.warning("Error parsing HTML with " + sourceUrl + ": " + e.getMessage());
        }
        return null;
    }

    private static String extractValue(String text, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }


    public static void loadPartsFromMultipleLinks(List<String> urls) {
        for (String url : urls) {
            loadPartsFromSingleLink(url);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        logger.info("Total parts loaded from all pages: " + parts.size());
    }


    public static List<VehiclePart> getAllParts() {
        return new ArrayList<>(parts);
    }


    public static void clearParts() {
        parts.clear();
        logger.info("All parts have been deleted from memory");
    }
}