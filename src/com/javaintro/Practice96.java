package com.javaintro;
import java.util.Scanner;
public class Practice96 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the traffic signal colors");
		String s=sc.nextLine();
		switch(s) {
		case "red"-> System.out.println("Stop");
		case "yellow"-> System.out.println("Wait");
		case "green" -> System.out.println("Go");
		default -> System.out.println("Invalid Signal");
	}

}
}
