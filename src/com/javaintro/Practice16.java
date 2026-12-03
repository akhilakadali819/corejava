package com.javaintro;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.math.BigDecimal;
public class Practice16 {
	public static void main(String[] args) {
	//	Practice16 t = new Practice16();
		BigInteger bi1=new BigInteger("1000");
		BigInteger bi2=new BigInteger("2000");
		BigDecimal bd1=new BigDecimal("124.00");
		BigDecimal bd2=new BigDecimal("12.00");
		System.out.println("BigInteger");
		System.out.println("Addition:"+bi1.add(bi2));
		System.out.println("Subtraction:"+bi1.subtract(bi2));
		System.out.println("Multiplication:"+bi1.multiply(bi2));
		System.out.println("Division:"+bi1.divide(bi2));
		System.out.println("---------------------------------");
		System.out.println("BigDecimal");
		System.out.println("Addition:"+bd1.add(bd2));
		System.out.println("Subtraction:"+bd1.subtract(bd2));
		System.out.println("Multiplication:"+bd1.multiply(bd2));
		System.out.println("Division:"+bd1.divide(bd2,2, RoundingMode.HALF_UP));
	}
}


