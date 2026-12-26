package com.javaintro;
import java.util.Scanner;
public class Practice101 {
    public static void main(String[] args) {
    	System.out.println("Welcome to Vcube Restaurant!!");
        Scanner sc = new Scanner(System.in);
        String yn="";
        double total_bill = 0;
        do {
        System.out.println("Enter a category:");
        String catg = sc.next();
        switch (catg) {
        case "veg" -> {
        	String vyn="";
            double totalvegbill = 0;
            do {
            System.out.println("Enter a veg item:");
            String item = sc.next();
            switch (item) {
            case "vb" -> {
                double vbprice = 500.00;
                System.out.println("Veg Biryani: " + vbprice);
                totalvegbill = totalvegbill + vbprice;
            }
            default -> System.out.println("Item is not available");
            }
            System.out.println("Do you want to continue with veg items? click y for yes N for No");
            vyn=sc.next();
        } while(vyn.equalsIgnoreCase("y"));
        System.out.println("Total veg price : " + totalvegbill);
        total_bill=total_bill+totalvegbill;
        System.out.println("**********************");
        System.out.println("Do you want to continue with another category...? click y for yes N for No");
        yn=sc.next();
        }
        case "nonveg" -> {
        	String nvyn="";
            double totalnonvegbill = 0;
            do {
            System.out.println("Enter a non-veg item:");
            String item = sc.next();
            switch (item) {
            case "chb" -> {
                double chbprice = 600.00;
                System.out.println("Non-Veg Biryani: " + chbprice);
                totalnonvegbill = totalnonvegbill + chbprice;
            }
            default -> System.out.println("Non-veg Item is not available");
            }
            System.out.println("Do you want to continue with non-veg items? click y for yes for No");
            nvyn=sc.next();
        } while(nvyn.equalsIgnoreCase("y"));
        
        
        System.out.println("Total Non veg Bill : " +  totalnonvegbill);
        System.out.println("*********************");
        total_bill=total_bill + totalnonvegbill;
        System.out.println("Do you want to continue with another category ..? Click Y for Yes N for No");
		yn = sc.next();
    }
        default -> System.out.println("Entered category is not available  !!");
		}

	} while (yn.equalsIgnoreCase("y"));

	System.out.println("Your Total Bill is : " + total_bill);

}

}    
    
   