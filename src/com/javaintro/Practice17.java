package com.javaintro;

public class Practice17 {
	String studentName;
	Integer rollNumber;
	Integer teluguMarks;
	Integer englishMarks;
	Integer mathsMarks;
	int totalMarks;
	double AverageMarks;
	void setDetails(String studentname,Integer rollnumber,Integer telugumarks,Integer englishmarks,Integer mathsmarks) {
		studentName  = studentname;
		rollNumber = rollnumber;
		teluguMarks = telugumarks;
		englishMarks = englishmarks;
		mathsMarks = mathsmarks;
	}
	void calculatetotal() {
		   int telugu = teluguMarks;
	        int english = englishMarks;
	        int maths = mathsMarks;

		totalMarks=telugu+english+maths;
	}
	void calculateaverage() {
		AverageMarks=totalMarks/3.0;
	}
	void displayDetails() {
		System.out.println("studentName:"+studentName);
		System.out.println("rollNumber:"+rollNumber);
		System.out.println("teluguMarks:"+teluguMarks);
		System.out.println("englishMarks:"+englishMarks);
		System.out.println("mathsMarks:"+mathsMarks);
		System.out.println("totalMarks:"+totalMarks);
		System.out.println("AverageMarks:"+AverageMarks);
	}
	public static void main(String[] args) {
		Practice17 t=new Practice17();
		t.setDetails("Akhila",123,90,97,100);
		t.calculatetotal();
		t.calculateaverage();
		t.displayDetails();
		
	}
}
