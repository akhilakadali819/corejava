package com.javaintro;

public class Practice34 {
	String carName;
	String Color;
	long Price;
	Practice34() {
		
	}
	Practice34(String carname,String color,long price) {
	carName=carname;
	Color=color;
	Price=price;
	}
	public static void main(String[] args) {
		Practice34 a = new Practice34();
		Practice34 b = new Practice34("BMW","Black",5000000);
		Practice34 c = new Practice34("Audi","White",4500000);
		System.out.println("CarName:"+a.carName);
		System.out.println("Carcolor:"+a.Color);
		System.out.println("Price:"+a.Price);
		System.out.println("*************************");
		
		System.out.println("CarName:"+b.carName);
		System.out.println("Carcolor:"+b.Color);
		System.out.println("Price:"+b.Price);
		System.out.println("*************************");

		System.out.println("CarName:"+c.carName);
		System.out.println("Carcolor:"+c.Color);
		System.out.println("Price:"+c.Price);


	}

}
