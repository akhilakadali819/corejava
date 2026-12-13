package com.javaintro;
	class Animal {
	String animalName;
	int age;
	Animal() {
		System.out.println("Animal constructor called");
	}
	}
	class Dog extends Animal {
		String breed;
		Dog() {
			super();
			System.out.println("Dog constructor called");
		}
	}
	public class Practice54 {
	public static void main(String[] args) {
		Dog s = new Dog();
		s.animalName="kutty";
		s.age=6;
		s.breed="German Shepherd";
		
		System.out.println("AnimalName:"+s.animalName);
		System.out.println("age : "+s.age);
		System.out.println("breed : "+s.breed);
		
	}

}
