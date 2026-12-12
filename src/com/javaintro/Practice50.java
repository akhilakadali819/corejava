package com.javaintro;

public class Practice50 {
	String brand;
	String model;
	String color;
	double price;
	int ram;
	Practice50() {	
		this("unknown");
		System.out.println("No-arg constructor");
	}
	Practice50(String brand) {
		this(brand,"unknown");
		System.out.println("one-arg constructor");
	}
	Practice50(String brand,String model) {
		this(brand,model,"unknown");
		System.out.println("Two-arg constructor");
	}
	Practice50(String brand,String model,String color) {
		this(brand,model,color,0.0);
		System.out.println("Three-arg constructor");
	}
	Practice50(String brand,String model,String color,double price) {
		this(brand,model,color,price,0);
		System.out.println("Four-arg constructor");
	}
	Practice50(String brand,String model,String color,double price,int ram) {
		this.brand=brand;
		this.model=model;
		this.color=color;
		this.price=price;
		this.ram=ram;
		System.out.println("Five-arg constructor");
	}
	void display() {
		System.out.println("brand of the mobile: " +brand);
	    System.out.println("model of the mobile: " +model);
	    System.out.println("color of the mobile: " +color);
	    System.out.println("price of the mobile: " +price);
	    System.out.println("ram of the mobile: " +ram);
	   
	}
	
	public static void main(String[] args) {
		Practice50 s=new Practice50();
		System.out.println("mobile Details:");
		s.display();
		

	}

}
