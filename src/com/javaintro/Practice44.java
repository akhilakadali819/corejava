package com.javaintro;

public class Practice44 {
	Long accountnumber;
	String accountholder;
	double balance;
	String branch;
	Practice44() {
	System.out.println("no-arg constructor");	
	}
	Practice44(Long accountNumber, String accountHolder) {
		System.out.println("two-arg constructor");
		this.accountnumber=accountNumber;
		this.accountholder=accountHolder;
		System.out.println("accountnumber:"+accountnumber);
		System.out.println("accountHolder:"+accountholder);
	}
	Practice44(Long accountNumber, String accountHolder,
	            double balance, String branch) {
		System.out.println("four-arg constructor");
		this.accountnumber=accountNumber;
		this.accountholder=accountHolder;
		this.balance=balance;
		this.branch=branch;
		
	}

	public static void main(String[] args) {
		Practice44 s = new Practice44();
		Practice44 s1 = new Practice44(1001002001L,"Akhila");
		Practice44 s2 = new Practice44(1001002001L,"Ravi",50000.75,"Hyderabad");
		System.out.println("accountnumber:"+s2.accountnumber);
		System.out.println("accountHolder:"+s2.accountholder);
		System.out.println("balance:"+s2.balance);
		System.out.println("branch:"+s2.branch);
		

	}

}
