package com.javaintro;
import java.util.Scanner;
public class Practice88 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Are you attending classes regularly");
        boolean Areyouattendingclassesregularly = sc.nextBoolean();
        System.out.println("practising Java 4 hours daily");
        boolean practisingJava4hoursdaily = sc.nextBoolean();
        System.out.println("Are you attending weekly tests");
        boolean Areyouattendingweeklytests = sc.nextBoolean();
        System.out.println("Are you attending mock interviews");
        boolean Areyouattendingmockinterviews = sc.nextBoolean();
        System.out.println("Are you completing daily assignments");
        boolean Areyoucompletingdailyassignments = sc.nextBoolean();
        if(Areyouattendingclassesregularly && practisingJava4hoursdaily && Areyouattendingweeklytests && Areyouattendingmockinterviews && Areyoucompletingdailyassignments) {
        	System.out.println("Congratulations!");
        	System.out.println("You are on the right track to get a job!");
        }
        else {
        	System.out.println("You need to improve your preparation!");
        }
	}

}
