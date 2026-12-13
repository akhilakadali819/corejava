package com.javaintro;
class House {
	String collegeName;
	String location;
	House(String collegename,String location) {
		this.collegeName=collegename;
		this.location=location;
		System.out.println("parameterized constructor");
	}
}
class Home extends House {
	int studentid;
	String studentname;
	Home(String collegename,String location,int studentid,String studentname) {
		super(collegename,location);
		this.studentid=studentid;
		this.studentname=studentname;
		System.out.println("child parameterized constructor");
	}
}

public class Practice57 {

	public static void main(String[] args) {
		Home s = new Home("SRKR","Bhimavaram",123,"Akhila");
System.out.println("CollegeName:"+s.collegeName);
System.out.println("Location:"+s.location);
System.out.println("StudentID:"+s.studentid);
System.out.println("StudentName:"+s.studentname);
	}

}
