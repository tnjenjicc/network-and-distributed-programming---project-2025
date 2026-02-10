package model;

import java.io.Serializable;

public class ReceiptItem implements Serializable{

	private static final long serialVersionUID = 1L;
	private String title;
	private int quantity;
	public ReceiptItem(String title, int quantity) {
		super();
		this.title = title;
		this.quantity = quantity;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return "ReceiptItem [title=" + title + ", quantity=" + quantity + "]";
	}
	
}
