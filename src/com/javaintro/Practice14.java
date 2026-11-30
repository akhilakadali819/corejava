package com.javaintro;

public class Practice14 {
	byte itemCount;
	double itemPrice;
	int discount;
	char grade;
	void calculateBill() {
	double exactDiscount=discount;
	double subtotal=itemCount*itemPrice;
	double finalBill=subtotal-(subtotal*exactDiscount/100);
	int roundedbill=(int)finalBill;
	int gradeCode=(int)grade;
    System.out.println("Final Bill: " + finalBill);
    System.out.println("Rounded Bill: " + roundedbill);
    System.out.println("Grade Code: " + gradeCode);
	}
	public static void main(String[] args) {
		Practice14 t = new Practice14();
		t.itemCount=5;
		t.itemPrice=100.50;
		t.discount=10;
		t.grade='A';
		t.calculateBill();

	}

}
