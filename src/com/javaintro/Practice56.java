package com.javaintro;
class Vehicle {
	String brand;
	Vehicle() {
		System.out.println("Vehicle no-arg");
	}
	Vehicle(String brand) {
		System.out.println("Vehicle Parameterized");
	}
}
class Car extends Vehicle {
	Car() {
		super();
		System.out.println("car No-arg constructor");
	}
	Car(String brand) {
	super(brand);
	this.brand="honda";
	System.out.println("car parameterized constructor");
	}
}
public class Practice56 {
	public static void main(String[] args) {
	Car a = new Car();
	Car b = new Car("honda");
System.out.println("brand of the car:"+b.brand);
	}

}
