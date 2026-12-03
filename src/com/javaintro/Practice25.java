package com.javaintro;

public class Practice25 {
static int bankCode=111;
static String bankName="SBI";
	public static void main(String[] args) {
		int bankCode=222;
		String bankName="HDFC";
		System.out.println("Localvariables:"+bankCode);
		System.out.println("Localvariables:"+bankName);
	//	Practice25 t = new Practice25();
		System.out.println("Staticvariables:"+Practice25.bankCode);
		System.out.println("Staticvariables:"+Practice25.bankName);
		

}
}
