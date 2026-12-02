package com.javaintro;

public class Practice21 {
	int priceofpencil=7;
	int user=100;
	int calculate;
	int Balance;
	int BalanceAmount;
	void calculatepencils() {
		calculate=user/priceofpencil;
		Balance=calculate*priceofpencil;
		BalanceAmount=user-Balance;
	}
	public static void main(String[] args) {
		Practice21 t=new Practice21();
		t.calculatepencils();
		System.out.println("calculatepencils:"+t.calculate);
		System.out.println("BalanceAmount:"+t.BalanceAmount);

	}

}
