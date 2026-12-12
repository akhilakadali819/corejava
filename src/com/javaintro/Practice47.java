package com.javaintro;


public class Practice47 {

    String brand;
    String model;
    String color;
    double price;
    int year;

    // No-arg constructor
    Practice47() {
        this("Unknown");
        System.out.println("No-arg constructor");
    }

    // One-arg constructor
    Practice47(String brand) {
        this(brand, "Not Available");
        System.out.println("One-arg constructor");
    }

    // Two-arg constructor
    Practice47(String brand, String model) {
        this(brand, model, "Not Available", 0.0);
        System.out.println("Two-arg constructor");
    }

    // Four-arg constructor
    Practice47(String brand, String model,
               String color, double price) {

        this(brand, model, color, price, 0);
        System.out.println("Four-arg constructor");
    }

    // Five-arg constructor
    Practice47(String brand, String model,
               String color, double price, int year) {

        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
        this.year = year;

        System.out.println("Five-arg constructor");
    }

    // Display method
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
        System.out.println("Year: " + year);
        System.out.println("-------------------");
    }

    public static void main(String[] args) {

        Practice47 c1 = new Practice47();
        c1.display();

        Practice47 c2 = new Practice47("Toyota");
        c2.display();

        Practice47 c3 =
            new Practice47("Toyota", "Fortuner");
        c3.display();

        Practice47 c4 =
            new Practice47("BMW", "X5", "Black", 9500000);
        c4.display();

        Practice47 c5 =
            new Practice47("Hyundai", "Creta",
                           "White", 1500000, 2026);
        c5.display();
    }
}
