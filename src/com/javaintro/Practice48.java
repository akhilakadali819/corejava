package com.javaintro;


public class Practice48 {

    int sid;
    String sname;
    String course;
    double fee;

    // No-arg constructor
    Practice48() {
        this(101);
        System.out.println("No-arg constructor");
    }

    // One-arg constructor
    Practice48(int sid) {
        this(sid, "Akhila");
        System.out.println("One-arg constructor");
    }

    // Two-arg constructor
    Practice48(int sid, String sname) {
        this(sid, sname, "Java Full Stack");
        System.out.println("Two-arg constructor");
    }

    // Three-arg constructor
    Practice48(int sid, String sname, String course) {
        this(sid, sname, course, 25000);
        System.out.println("Three-arg constructor");
    }

    // Four-arg constructor
    Practice48(int sid, String sname,
            String course, double fee) {

        this.sid = sid;
        this.sname = sname;
        this.course = course;
        this.fee = fee;

        System.out.println("Four-arg constructor");
    }

    void display() {
        System.out.println("Student ID: " + sid);
        System.out.println("Student Name: " + sname);
        System.out.println("Course: " + course);
        System.out.println("Fee: " + fee);
    }

    public static void main(String[] args) {

        Practice48 s1 = new Practice48();

        System.out.println("Student Details");

        s1.display();
    }
}
