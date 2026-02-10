package model;

public class Vehicle {

    private String brand;
    private String model;
    private int yearOfManufacture;
    private String chassisNumber;
    private String registrationNumber;
    private String fuelType;
    private int mileage;
    private String dateOfLastService;
    
    public Vehicle() {
        super();
    }
    
    public Vehicle(String brand, String model, int yearOfManufacture, String chassisNumber, String registrationNumber,
            String fuelType, int mileage, String dateOfLastService) {
        super();
        this.brand = brand;
        this.model = model;
        this.yearOfManufacture = yearOfManufacture;
        this.chassisNumber = chassisNumber;
        this.registrationNumber = registrationNumber;
        this.fuelType = fuelType;
        this.mileage = mileage;
        this.dateOfLastService = dateOfLastService;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public void setBrand(String brand) {
        this.brand = brand;
    }
    
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public int getYearOfManufacture() {
        return yearOfManufacture;
    }
    
    public void setYearOfManufacture(int yearOfManufacture) {
        this.yearOfManufacture = yearOfManufacture;
    }
    
    public String getChassisNumber() {
        return chassisNumber;
    }
    
    public void setChassisNumber(String chassisNumber) {
        this.chassisNumber = chassisNumber;
    }
    
    public String getRegistrationNumber() {
        return registrationNumber;
    }
    
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
    
    public String getFuelType() {
        return fuelType;
    }
    
    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }
    
    public int getMileage() {
        return mileage;
    }
    
    public void setMileage(int mileage) {
        this.mileage = mileage;
    }
    
    public String getDateOfLastService() {
        return dateOfLastService;
    }
    
    public void setDateOfLastService(String dateOfLastService) {
        this.dateOfLastService = dateOfLastService;
    }
    
    @Override
    public String toString() {
        return "Vehicle [brand=" + brand + ", model=" + model + ", yearOfManufacture=" + yearOfManufacture
                + ", chassisNumber=" + chassisNumber + ", registrationNumber=" + registrationNumber + ", fuelType="
                + fuelType + ", mileage=" + mileage + ", dateOfLastService=" + dateOfLastService + "]";
    }
}