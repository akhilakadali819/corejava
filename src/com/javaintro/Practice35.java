package com.javaintro;

public class Practice35 {
	int bookID;
	String bookName;
	String bookAuthor;
	double Price;
	Practice35(int bookid,String bookname,String bookauthor,double price ){
	bookID=bookid;
	bookName=bookname;
	bookAuthor=bookauthor;
	Price=price;
	}
	public static void main(String[] args) {
		Practice35 a = new Practice35(11,"Java The Complete Reference","Herbert Schildt",850);
		Practice35 b = new Practice35(12,"Head First Java","Kathy Sierra",750);
		System.out.println("bookID:"+a.bookID);
		System.out.println("bookName:"+a.bookName);
		System.out.println("Price:"+a.Price);
		System.out.println("**************************");
		
		System.out.println("bookID:"+b.bookID);
		System.out.println("bookName:"+b.bookName);
		System.out.println("Price:"+b.Price);
		
	}

}
