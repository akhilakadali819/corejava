package com.javaintro;

public class Practice41 {
     int sid;
     String sname;
     String course;
     double fee;
     Practice41() {
    	 this.sid=101;
    	 this.sname="Akhila";
    	 this.course="java";
    	 this.fee=27000; 
     }
     
	public static void main(String[] args) {
		Practice41 s = new Practice41();
		Practice41 s1 = new Practice41();
		s1.sid=102;
   	    s1.sname="sneha";
   	    s1.course="python";
   	    s1.fee=25000; 
		System.out.println("studentid:"+s.sid);
		System.out.println("studentName:"+s.sname);
		System.out.println("studentcourse:"+s.course);
		System.out.println("studentFee:"+s.fee);
		System.out.println("***************************");
		System.out.println("studentid:"+s1.sid);
		System.out.println("studentName:"+s1.sname);
		System.out.println("studentcourse:"+s1.course);
		System.out.println("studentFee:"+s1.fee);
	}

}
