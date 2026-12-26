package com.javaintro;
import java.util.Scanner;
public class Practice92 {
	public static void main(String[] args) {
		//double billing;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the units");
		int unit = sc.nextInt();
		if(unit<=50) {
			double billing = unit*0.50;
			System.out.println(billing);
		}
		else if(unit>=51 && unit<=150) {
			double billing = unit*0.75;
			System.out.println(billing);
		}
		else if(unit>=151 && unit<=250) {
			double billing = unit*1.20;
			System.out.println(billing);
		}
		else if(unit>250) {
			double billing = unit*1.50;
			System.out.println(billing);
		}
	}

}
