package com.javaintro;

class Parent {

    Parent(int a) {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {

    Child() {
    	super(100);
        System.out.println("Child constructor");
    }

    public static void main(String[] args) {
        Child c = new Child();
    }
}
