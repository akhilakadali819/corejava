package com.javaintro;
import java.util.Scanner;
public class Practice71 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number:");
	int a = sc.nextInt();
	if((a & 1)==0) {
		System.out.println(a+"is a even number:");
	}
	else {
		System.out.println(a+"is odd number:");
	}
	

	}

}
