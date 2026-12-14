package com.javaintro;

public class Practice59 {
	String ProductName;
	int price;
	Practice59(String productName,int price) {
		this.ProductName=productName;
		this.price=price;
		System.out.println("parameterized constructor");
	}

	public static void main(String[] args) {
		Practice59 s = new Practice59("Samsung",80000);
s.display();
	
}
	void display() {
		System.out.println("ProductName:"+ProductName);
		System.out.println("ProductPrice:"+price);
	}

}
