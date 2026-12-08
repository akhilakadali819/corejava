package com.javaintro;

public class Practice36 {
	String brand;
	String Processor;
	String ram;
	double price;
	Practice36() {
		brand = "Unknown";
		Processor = "Not Assigned";
		ram = "0GB";
		price = 0.0;
	}
    Practice36(String brand,String Processor,String ram,double price) {
		this.brand=brand;
		this.Processor=Processor;
		this.ram=ram;
		this.price=price;
	}

	public static void main(String[] args) {
		Practice36 b = new Practice36();
	Practice36 a = new Practice36("HP","Intel Core i5","16GB",65000.0);
    System.out.println("Brand:"+b.brand);
    System.out.println("Processor:"+b.Processor);
    System.out.println("Ram:"+b.ram);
    System.out.println("Price:"+b.price);
    System.out.println("*********************");
    
    System.out.println("Brand:"+a.brand);
    System.out.println("Processor:"+a.Processor);
    System.out.println("Ram:"+a.ram);
    System.out.println("Price:"+a.price);
    
    
	}

}
