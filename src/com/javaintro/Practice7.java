package com.javaintro;
public class Practice7 {
	int productId;
	String productName;
	int productprice;
	int productQuantity;
	void setDetails(int productid,String productname,int price,int quantity) {
    productId=productid;
    productName= productname;
    productprice=price;
    productQuantity=quantity;
   
	}
	void display() {
	System.out.println("productId:"+productId);	
	System.out.println("productName:"+productName);	
	System.out.println("productprice:"+productprice);	
	System.out.println("productQuantity:"+productQuantity);	
	System.out.println("total price : " + productprice * productQuantity);
	System.out.println("----------------------------------");	
	}
	public static void main(String[] args) {
		Practice7 a = new Practice7();
		Practice7 b = new Practice7();
		Practice7 c = new Practice7();
		a.setDetails(10,"Rice",5000,5);
		b.setDetails(20,"sugar",3000,2);
		c.setDetails(30,"salt",200,1);
		a.display();
		b.display();
		c.display();
		
	}

}
