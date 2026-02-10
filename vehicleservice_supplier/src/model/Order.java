package model;

public class Order {

	private String number;
	private String name;
	private double price;
	private int quantity;
	
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Order(String number, String name, double price, int quantity) {
		super();
		this.number = number;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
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
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return  number + "%%%" + name + "%%%" + price + "%%%" + quantity;
		
	}
}
