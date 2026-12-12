package com.javaintro;

public class Practice46 {
	String brand;
	String model;
	String color;
	double price;
	int year;
	Practice46() {	
		System.out.println("No-arg constructor");
	}
	Practice46(String brand) {
		this.brand=brand;
		System.out.println("one-arg constructor");
		//System.out.println("brand of the car:"+brand);
	}
	Practice46(String brand,String model) {
		this.brand=brand;
		 this.model=model;
	
		System.out.println("Two-arg constructor");
		//System.out.println("brand of the car:"+brand);
	   // System.out.println("model of the car:"+model);
	}
	Practice46(String brand,String model, String color,double price) {
		this.brand=brand;
		 this.model=model;
		 this.color=color;
		 this.price=price;
		System.out.println("Four-arg constructor");
		//System.out.println("brand of the car:"+brand);
	    //System.out.println("model of the car:"+model);
	   // System.out.println("color of the car:"+color);
	    //System.out.println("price of the car:"+price);
	}
    Practice46(String brand,String model, String color,double price,int year) {
    	System.out.println("Five-arg constructor");
    	this.brand=brand;
		 this.model=model;
		 this.color=color;
		 this.price=price;
		 this.year=year;
	}
	
	public static void main(String[] args) {
		
		Practice46 s = new Practice46();
		s.display();
		Practice46 s1 = new Practice46("Toyota");
		s1.display();
		Practice46 s2 = new Practice46("Toyota", "Fortuner");
		s2.display();
		Practice46 s3 = new Practice46("BMW", "X5", "Black", 9500000);
		s3.display();
		Practice46 s4 = new Practice46("Hyundai", "Creta", "White", 1500000, 2026);
		s4.display();
	}
		void display() {
	    System.out.println("brand of the car:"+brand);
	    System.out.println("model of the car:"+model);
	    System.out.println("color of the car:"+color);
	    System.out.println("price of the car:"+price);
	    System.out.println("year of the car:"+year);
		

	}

}
