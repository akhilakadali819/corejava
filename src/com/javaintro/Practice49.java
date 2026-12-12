package com.javaintro;

public class Practice49 {
int eid;
String ename;
String department;
String location;
Practice49() {
	this(101);
	System.out.println("No-arg constructor");
}
Practice49(int eid) {
	this(eid,"Akhila");
	System.out.println("one-arg constructor");
}
Practice49(int eid,String ename) {
	this(eid,ename,"IT");
	System.out.println("two-arg constructor");
}
Practice49(int eid,String ename,String department) {
	this(eid,ename,department,"hyderbad");
	System.out.println("Three-arg constructor");
}
Practice49(int eid,String ename,String department,String location) {
	this.eid=eid;
	this.ename=ename;
	this.department=department;
	this.location=location;
	System.out.println("four-arg constructor");
}
void display() {
    System.out.println("employee ID: " + eid);
    System.out.println("employee Name: " + ename);
    System.out.println("employee department: " + department);
    System.out.println("employee location: " + location);
   
}
   public static void main(String[] args) {
	Practice49 s = new Practice49();
	System.out.println("employee details:");
s.display();
	}

}
