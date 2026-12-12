package com.javaintro;

public class Practice43 {
	String brand;
	String model;
	double price;
	int ram;
	int storage;
	Practice43() {
	System.out.println("No-arg constructor");
	}
	Practice43(String brand) {
		System.out.println("one-arg constructor");
		this.brand=brand;
		 System.out.println("brand of the mobile:"+brand);
	}
	Practice43(String brand, String model,
		       double price, int ram, int storage) {
		System.out.println("five-arg constructor");
		this.brand=brand;
		this.model=model;
		this.ram=ram;
		this.storage=storage;
		
	}
	public static void main(String[] args) {
		Practice43 s2 = new Practice43();
		Practice43 s1 = new Practice43("Apple");
		Practice43 s = new Practice43("Samsung","Galaxy S24",75000,8,256);
		s.display();
	}
		void display() {
         System.out.println("brand of the mobile:"+brand);
         System.out.println("model of the mobile:"+model);
         System.out.println("Ram of the mobile:"+ram);
         System.out.println("Storage of the mobile:"+storage);
		}
}
		


