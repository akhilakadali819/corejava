package com.javaintro;

public class Practice68 {

	public static void main(String[] args) {
		int a=7;
		int b=3;
		int c=5;
		int x=4;
		int y=2;
		System.out.println(a++ + ++b * c++ - --a + b++ * ++c
			      + x++ * ++y - --x + y++);
		
		System.out.println("a="+a);
		System.out.println("b="+b);
		System.out.println("c="+c);
		System.out.println("x="+x);
		System.out.println("y="+y);
	}

}
