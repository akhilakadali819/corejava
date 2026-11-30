package com.javaintro;

public class Practice11 {
	int a=10;
	int b=20;
	void add() {
		System.out.println("Addition:" +(a+b));
	}
	void sub() {
		System.out.println("Subtraction:" + (a-b));
	}
	void mul() {
		System.out.println("Multiplication:" + (a*b));
	}
	void div() {
		System.out.println("Division:" + (a/b));
	}
	void mod() {
		System.out.println("Modulus:" + (a%b));
	}

	public static void main(String[] args) {
		Practice11 a =new Practice11();
		a.add();
		a.sub();
		a.mul();
		a.div();
		a.mod();

	}
}
