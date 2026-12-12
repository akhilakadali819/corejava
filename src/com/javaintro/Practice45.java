package com.javaintro;

public class Practice45 {
	int length;
	int breadth;
	int area;
	int perimeter;
	Practice45(int length,int breadth) {
		this.length=length;
		this.breadth=breadth;
		//this.area=area;
		//this.perimeter=perimeter;
		area=length*breadth;
		perimeter=2*(length+breadth);
	}
	public static void main(String[] args) {
		Practice45 s = new Practice45(4,4);
		System.out.println("Length: " + s.length);
		System.out.println("Breadth: " + s.breadth);
		System.out.println("Area: " + s.area);
		System.out.println("Perimeter: " + s.perimeter);

	}

}
