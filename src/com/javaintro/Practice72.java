package com.javaintro;

public class Practice72 {
		int tel;
		int eng;
		int math;
		int total;
		int avg;
		void display(int tel,int eng,int math) {
			total = tel+eng+math;
			avg = total/3;
			System.out.println(tel);
			System.out.println(eng);
			System.out.println(math);
			
		}
		public static void main(String[] args) {
			Practice72 s = new Practice72();
			s.display(80,80,70);
		System.out.println("total:"+s.total);
		System.out.println("avarage:"+s.avg);

	}

}
