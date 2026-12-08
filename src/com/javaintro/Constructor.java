package com.javaintro;

public class Constructor {
	  int add(int a,int b){
		return a+b;	
	}
	  int sub(int a,int b) {
		  return a-b;
	  }
	  int mul(int a,int b) {
		  return a*b;
	  }

	  int Div(int a,int b) {
		  return a/b;
	  }


	public static void main(String[] args) {
	Constructor c = new Constructor();
	//c.sub(20,10);
	//c.mul(20,10);
	//c.Div(20,10);
	int Result = c.add(10,20);
	int Result1=c.sub(Result,2);
	int Result2=c.mul(Result1,3);
	int Result3=c.Div(Result2,5);
	
	System.out.println("Addition:"+Result);
	System.out.println("Subtraction:"+Result1);
	System.out.println("Multiplication:"+Result2);
	System.out.println("divided:"+Result3);
	}

}
