package com.javaintro;

public class Practice42 {
	 int eid;
	 String ename;
	 double basicSalary;
	 double bonus;
	 double totalSalary;
	 Practice42(int eid,String ename,double basicSalary,double bonus) {
		 this.eid=eid;
		 this.ename=ename;
		 this.basicSalary=basicSalary;
		 this.bonus=bonus;
		 totalSalary=basicSalary+bonus;
	 }
	public static void main(String[] args) {
		Practice42  s=new Practice42(121,"Akhila",80000,3000);
System.out.println("EmployeeID:"+s.eid);
System.out.println("EmployeeName:"+s.ename);
System.out.println("EmployeebasicSalary:"+s.basicSalary);
System.out.println("EmployeeBonus:"+s.bonus);
System.out.println("EmployeetotalSalary:"+s.totalSalary);
	}

}
