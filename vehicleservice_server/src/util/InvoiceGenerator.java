package util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import model.User;
import model.Vehicle;
import model.Appointment;

public class InvoiceGenerator {
    
    public static byte[] generateInvoiceZip(User user, Appointment appointment, String serviceDescription) {
        try {
            String invoiceContent = generateInvoiceContent(user, appointment, serviceDescription);
            
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ZipOutputStream zos = new ZipOutputStream(baos);
            
            String fileName = "faktura_" + user.getUsername() + "_" + 
                            new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".txt";
            ZipEntry entry = new ZipEntry(fileName);
            zos.putNextEntry(entry);
            zos.write(invoiceContent.getBytes("UTF-8"));
            zos.closeEntry();
            zos.close();
            
            return baos.toByteArray();
            
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private static String generateInvoiceContent(User user, Appointment appointment, String serviceDescription) {
        StringBuilder sb = new StringBuilder();
        
        sb.append("===========================================\n");
        sb.append("              FAKTURA\n");
        sb.append("===========================================\n\n");
        
        sb.append("Datum izdavanja: ").append(new SimpleDateFormat("dd.MM.yyyy HH:mm").format(new Date())).append("\n");
        sb.append("Broj fakture: INV-").append(System.currentTimeMillis()).append("\n\n");
        
        sb.append("-------------------------------------------\n");
        sb.append("PODACI O KORISNIKU:\n");
        sb.append("-------------------------------------------\n");
        sb.append("Ime i prezime: ").append(user.getFirstName()).append(" ").append(user.getLastName()).append("\n");
        sb.append("Adresa: ").append(user.getAddress()).append("\n");
        sb.append("Telefon: ").append(user.getPhoneNumber()).append("\n");
        sb.append("Email: ").append(user.getEmail()).append("\n\n");
        
        if (user.getVehicle() != null) {
            Vehicle vehicle = user.getVehicle();
            sb.append("-------------------------------------------\n");
            sb.append("PODACI O VOZILU:\n");
            sb.append("-------------------------------------------\n");
            sb.append("Marka: ").append(vehicle.getBrand()).append("\n");
            sb.append("Model: ").append(vehicle.getModel()).append("\n");
            sb.append("Godina proizvodnje: ").append(vehicle.getYearOfManufacture()).append("\n");
            sb.append("Registarski broj: ").append(vehicle.getRegistrationNumber()).append("\n");
            sb.append("Broj šasije: ").append(vehicle.getChassisNumber()).append("\n");
            sb.append("Tip goriva: ").append(vehicle.getFuelType()).append("\n");
            sb.append("Kilometraža: ").append(vehicle.getMileage()).append(" km\n\n");
        }
        
        sb.append("-------------------------------------------\n");
        sb.append("PODACI O USLUZI:\n");
        sb.append("-------------------------------------------\n");
        sb.append("Datum servisa: ").append(appointment.getDate()).append("\n");
        sb.append("Vrijeme servisa: ").append(appointment.getTime()).append("\n");
        sb.append("Vrsta usluge: ").append(appointment.getType().toString()).append("\n");
        sb.append("Opis: ").append(serviceDescription).append("\n\n");
        
        sb.append("-------------------------------------------\n");
        sb.append("SPECIFIKACIJA TROŠKOVA:\n");
        sb.append("-------------------------------------------\n");
        
        double serviceCost = calculateServiceCost(appointment.getType());
        double partsCost = 0.0; 
        double totalCost = serviceCost + partsCost;
        double tax = totalCost * 0.17; 
        double finalAmount = totalCost + tax;
        
        sb.append("Usluga servisa: ").append(String.format("%.2f", serviceCost)).append(" KM\n");
        sb.append("Dijelovi: ").append(String.format("%.2f", partsCost)).append(" KM\n");
        sb.append("Ukupno (bez PDV): ").append(String.format("%.2f", totalCost)).append(" KM\n");
        sb.append("PDV (17%): ").append(String.format("%.2f", tax)).append(" KM\n");
        sb.append("UKUPNO ZA NAPLATU: ").append(String.format("%.2f", finalAmount)).append(" KM\n\n");
        
        sb.append("===========================================\n");
        sb.append("Hvala vam što ste izabrali naš servis!\n");
        sb.append("===========================================\n");
        
        return sb.toString();
    }
    
    private static double calculateServiceCost(model.ServiceType serviceType) {
        switch (serviceType) {
            case REGULAR_SERVICE:
                return 150.0;
            case REPAIR:
                return 250.0;
            default:
                return 100.0;
        }
    }
}