package com.javaintro;

public class Practice29 {
	double Priceofmobile=15000;
	 long Bankbalance=5000000000L;
	 float gstamount;
	 double discountamount;
 
	 double gst(double Priceofmobile,float gst) {
		double gstamount=Priceofmobile*18.5f/100;
		 return gstamount;
	 }
	double discount(double Priceofmobile,double discount) {
		double discountamount=Priceofmobile*12.5/100;
		return discountamount;
	}
		double totalsalary(double priceofmobile,double gstamount,double discountamount) {
		 double ts=priceofmobile+gstamount-discountamount;
		 return ts;
		}
		public static void main(String args[]) {
			Practice29 t = new Practice29();
			double gst1=t.gst(t.Priceofmobile,t.gstamount);
		    double discount1=t.discount(t.Priceofmobile,t.discountamount);
		    double totalsalary=t.totalsalary(t.Priceofmobile,gst1,discount1);
		    System.out.println("Priceofmobile:"+t.Priceofmobile);
		    System.out.println("Bankbalance:"+t.Bankbalance);
		    System.out.println("GSTAmount:"+gst1);
		    System.out.println("DiscountAmount:"+discount1);
		    System.out.println("TotalSalary:"+totalsalary);

	}

}
