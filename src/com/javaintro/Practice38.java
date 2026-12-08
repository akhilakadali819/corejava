package com.javaintro;

public class Practice38 {
	int sid;
	String sname;
	int telmarks;
	int engmarks;
	int mathsmarks;
	Practice38(){
		
	}
    Practice38(int sid,String sname,int telmarks,int engmarks,int mathsmarks){
		this.sid=sid;
		this.sname=sname;
		this.telmarks=telmarks;
		this.engmarks=engmarks;
		this.mathsmarks=mathsmarks;
	}
    int calculatetotalmarks() {
    	int total=telmarks+engmarks+mathsmarks;
    	return total;
    }
    double calculateAverage() {
    	double average=calculatetotalmarks()/3;
    	return average;
    }
	public static void main(String[] args) {
		Practice38 a=new Practice38(101,"Akhila",85,90,95);
		System.out.println("studentID:"+a.sid);
		System.out.println("studentName:"+a.sname);
		System.out.println("TotalMarks:"+a.calculatetotalmarks());
		System.out.println("Average:"+a.calculateAverage());
	}

}
