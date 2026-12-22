package com.javaintro;
import java.util.Scanner;
public class Practice86 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the accountbalance");
		double accountbalance = sc.nextDouble();
		System.out.println("enter the withdrawalamount");
		double withdrawalamount = sc.nextDouble();
		boolean ATMcard = true;
        if(accountbalance>=withdrawalamount && ATMcard) {
        	System.out.println("Withdrawal Successful");
        }
        else {
        	System.out.println("Withdrawal Failed");
        }
	}


}
