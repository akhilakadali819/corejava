package com.javaintro;

public class Practice61 {
	long accountNumber;
	String accountHolderName;
	double balance;
	Practice61(long accountNumber,String accountHolderName,double balance) {
		this.accountNumber=accountNumber;
		this.accountHolderName=accountHolderName;
		this.balance=balance;
	}
	void deposit(double amount) {
		balance=balance+amount;
		System.out.println("Deposit Amount:"+amount);
	}
	void withdraw(double amount) {
		if(amount<=balance) {
			balance=balance-amount;
			System.out.println("Withdraw Amount:"+amount);
		}
		else {
			System.out.println("Insufficient Balance");
		}
	}
	void Checkbalance() {
		System.out.println("Available Balance:"+balance);
	}
	void displaydetails() {
		System.out.println("AccountNumber:"+accountNumber);
		System.out.println("AccountHolderName:"+accountHolderName);
		System.out.println("Balance:"+balance);
	}
	public static void main(String[] args) {
		Practice61 s = new Practice61(1234567,"Akhila",10000);
		s.displaydetails();
		s.deposit(5000);
		s.withdraw(2000);
		s.Checkbalance();

	}

}
