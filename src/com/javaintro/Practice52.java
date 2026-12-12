package com.javaintro;


class College {

    String collegeName;
    String location;

    College(String collegeName, String location) {

        this.collegeName = collegeName;
        this.location = location;

    }
}

class Student23 extends College {

    int sid;
    String sname;
    String course;

    Student23() {

        super("SRKR", "Bhimavaram");

        this.sid = 101;
        this.sname = "Akhila";
        this.course = "ECE";

        System.out.println("Student23 Constructor Called");
    }
}

class Student24 extends Student23 {

    int marks;
    String grade;

    Student24() {

        this.marks = 90;
        this.grade = "A";

        System.out.println("Student24 Constructor Called");
    }

    
}

public class Practice52 extends Student24 {

    public static void main(String[] args) {

    	Practice52 s = new Practice52();

        s.display();
        

    }
    void display() {

        System.out.println("College Details:");

        System.out.println("College Name: " + super.collegeName);
        System.out.println("College Location: " + super.location);

        System.out.println("************************");

        System.out.println("Student Details:");

        System.out.println("Student ID: " + super.sid);
        System.out.println("Student Name: " + super.sname);
        System.out.println("Student Course: " + super.course);

        System.out.println("************************");

        System.out.println("Student24 Details:");

        System.out.println("Marks: " + this.marks);
        System.out.println("Grade: " + this.grade);
    }
}
