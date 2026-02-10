package model;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

public class Receipt implements Serializable{

	private static final long serialVersionUID = 1L;
	private List<ReceiptItem> items;
	private double PDV;
	private String date;
	private double totalPrice;

	public Receipt() {
		this.items = new ArrayList<>();
		Date date1 = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("MMMM dd, yyyy");
		this.date = sdf.format(date1);
		
		calculatePDV();
	}
	
    public List<ReceiptItem> getItems() {
		return items;
	}

	public void setItems(List<ReceiptItem> items) {
		this.items = items;
	}

	public void addItem(ReceiptItem item) {
        items.add(item);
    }

	public double getPDV() {
		return PDV;
	}

	public void setPDV(double pDV) {
		PDV = pDV;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public double getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public void calculatePDV() {
	    double total = 0.0;
	    for (ReceiptItem ri : items) {
	        double itemPrice = calculateItemPrice(ri);
	        total += itemPrice * ri.getQuantity();
	    }
	    this.totalPrice = total;
	    this.PDV = total * 0.17;
	}

	
    private double calculateItemPrice(ReceiptItem item) {
        return new Random().nextInt(100) + 1.0;
    }
    

	
}
