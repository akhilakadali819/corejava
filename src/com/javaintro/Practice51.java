package com.javaintro;
public class Practice51 {
 static class Animal {
	String breed="Labrador";
	int age=5;
}

	static  class Dog extends Animal {
		String breed = "German Shepherd";
	    int age = 4;
	
	void DogInfo() {
		System.out.println("ParentDetails:");
		System.out.println("ParentDetails:"+super.breed);
		System.out.println("ParentDetails:"+super.age);
		System.out.println("***************************");
		System.out.println("ChildDetails:");
		System.out.println("ChildDetails:"+this.breed);
		System.out.println("ChildDetails:"+this.age);
	}
	}

	public static void main(String[] args) {
		Dog s = new Dog();
		s.DogInfo();

	}

}
