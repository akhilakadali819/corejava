package com.javaintro;

public class Student {
	int sid;
	String sname;
	int smarks;
	Student() {
		sid=101;
		sname="Akhila";
		smarks=85;
	}

	public static void main(String[] args) {
		Student s = new Student();
     System.out.println("StudentID:"+s.sid);
     System.out.println("StudentName:"+s.sname);
     System.out.println("StudentMarks:"+s.smarks);
      
	}

}
