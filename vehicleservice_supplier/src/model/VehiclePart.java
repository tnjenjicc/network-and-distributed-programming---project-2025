package model;

public class VehiclePart {

	private String number;
	private String name;
	private String manufacturer;
	private double price;
	private String description;
	private String imageUrl;
	public VehiclePart() {
		super();
		// TODO Auto-generated constructor stub
	}
	public VehiclePart(String number, String name, String manufacturer, double price, String description, String imageUrl) {
		super();
		this.number = number;
		this.name = name;
		this.manufacturer = manufacturer;
		this.price = price;
		this.description = description;
		this.imageUrl = imageUrl;
	}
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getManufacturer() {
		return manufacturer;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	@Override
	public String toString() {
		return  number + "%%%" + name + "%%%" + manufacturer + "%%%" + price + "%%%" + description + "%%%" + imageUrl;
		
	}
	
	
	
}
