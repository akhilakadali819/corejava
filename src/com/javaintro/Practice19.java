package com.javaintro;

public class Practice19 {
	Integer productId;
	String productName;
	Integer quantity;
	Double price;
	Integer discount;
	Double Subtotal;
	Double DiscountAmount;
	Double FinalBill;
	void setDetails(Integer Productid,String Productname,Integer Quantity,Double Price,Integer Discount) {
		productId=Productid;
		productName=Productname;
		quantity=Quantity;
		price=Price;
		discount=Discount;
	}
	void calculateBill() {
		Subtotal=quantity*price;
		DiscountAmount=Subtotal*discount/100;
		FinalBill=Subtotal-DiscountAmount;
	}
	void displayBill() {
		 System.out.println("Product ID: " + productId);
		    System.out.println("Product Name: " + productName);
		    System.out.println("Quantity: " + quantity);
		    System.out.println("Price: " + price);
		    System.out.println("Discount: " + discount);
		    System.out.println("Subtotal: " + Subtotal);
		    System.out.println("Discount Amount: " + DiscountAmount);
	System.out.println("FinalBill:"+FinalBill);	
	}
	public static void main(String[] args) {
		Practice19 t=new Practice19();
		t.setDetails(123,"Rice",5,5000.00,40);
		t.calculateBill();
		t.displayBill();

	}

}
