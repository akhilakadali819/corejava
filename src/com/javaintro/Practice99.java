
package com.javaintro;

import java.util.Scanner;

public class Practice99 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the units : ");

        int unit = sc.nextInt();

        double billing = 0;

        switch (unit / 50) {

        case 0 -> billing = unit * 0.50;

        case 1, 2 -> billing = (50 * 0.50)
                + ((unit - 50) * 0.75);

        case 3, 4, 5 -> billing = (50 * 0.50)
                + (100 * 0.75)
                + ((unit - 150) * 1.20);

        default -> billing = (50 * 0.50)
                + (100 * 0.75)
                + (100 * 1.20)
                + ((unit - 250) * 1.50);

        }

        if (unit >= 0) {
            System.out.println("Total Electricity Bill : " + billing);
        }
        else {
            System.out.println("Invalid Units");
        }

        sc.close();
    }
}
