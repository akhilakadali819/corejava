package com.javaintro;

public class Practice20 {
	Integer accountNumber;
	String holderName;
	Double balance;
	void setDetails(Integer accountnumber,String holdername,Double Balance) {
		accountNumber=accountnumber;
		holderName=holdername;
		balance=Balance;
	}
	void deposit(Integer amount) {
		double currentBalance=balance;
		int depositAmount=amount;
		currentBalance=currentBalance+depositAmount;
		balance=currentBalance;
		System.out.println("Amount Deposited:"+amount);
	}
	void withdraw(Integer amount) {
		double currentBalance=balance;
		int withdrawAmount=amount;
		if(withdrawAmount<=currentBalance) {
		currentBalance=currentBalance-withdrawAmount;
		balance=currentBalance;
		System.out.println("Amount withdraw:"+amount);
	    }
       else {
        System.out.println("Insufficient Balance");
		}
	}
	void displayBalance() {
		System.out.println("AccountNumber:"+accountNumber);
		System.out.println("HolderName:"+holderName);
		System.out.println("Available Balance:"+ balance);
		System.out.println("-------------------------------");	
	}
	public static void main(String[] args) {
		Practice20 t=new Practice20();
		t.setDetails(12345,"Akhila",10000.0);
		t.deposit(2000);
		t.displayBalance();
		t.withdraw(3000);
		t.displayBalance();
		t.withdraw(15000);
		t.displayBalance();
	}

}
