package com.javaintro;

public class Mobile {
	String  brand;
	int price;
	int ram;
	Mobile() {
		brand="samsung";
		price=15000;
		ram=8;
			
	}

	public static void main(String[] args) {
		Mobile m=new Mobile();
   System.out.println("Mobilebrand:"+m.brand);
   System.out.println("Mobileprice:"+m.price);
   System.out.println("Mobileram:"+m.ram);
	}

}
