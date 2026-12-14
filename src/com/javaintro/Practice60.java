package com.javaintro;


public class Practice60 {

    String ProductName;
    int price;

    // Parameterized Constructor
    Practice60(String productName, int price) {
        this.ProductName = productName;
        this.price = price;
        System.out.println("Parameterized constructor");
    }

    // Copy Constructor
    Practice60(Practice60 p) {
        this.ProductName = p.ProductName;
        this.price = p.price;
        System.out.println("Copy constructor");
    }

    public static void main(String[] args) {

        Practice60 s1 = new Practice60("Samsung", 80000);

        Practice60 s2 = new Practice60(s1);

        s1.display();
        s2.display();
    }

    void display() {
        System.out.println("ProductName: " + ProductName);
        System.out.println("ProductPrice: " + price);
    }
}
