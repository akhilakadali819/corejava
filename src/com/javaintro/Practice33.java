package com.javaintro;

public class Practice33 {
	int pID;
	String pName;
	double Price;
	Practice33() {
	//Practice33 a = new Practice33();	
	}
	Practice33(int pid,String pname,double price){
	    pID=pid;
		pName=pname;
		Price=price;
		//Practice33 b = new Practice33();	
	}

	public static void main() {
		Practice33 a = new Practice33();
		Practice33 b = new Practice33(2,"laptop",70000);
	System.out.println("ProductID:"+a.pID);
	System.out.println("ProductName:"+a.pName);
	System.out.println("ProductPrice:"+a.Price);
	System.out.println("************************");;
	
	System.out.println("ProductID:"+b.pID);
	System.out.println("ProductName:"+b.pName);
	System.out.println("ProductPrice:"+b.Price);
	}
}
	


