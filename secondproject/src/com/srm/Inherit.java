package com.srm;

class Emp{
	int eno =101;
	String ename = "Ravi";
	Emp(){
		System.out.println("From Emp Constructor");
	}
	Emp(int x){
		System.out.println("From Emp Constructor");
		this.eno=x;
	}
	public String getDetails() {
		return eno +"- -" + ename;
		}
}
class Manager extends Emp{
	String dept ="IT";
	Manager (){
		super(544);
		System.out.println("From manager Constr. .");
			
		}
	
	
	public String getDetails() {
		return super.getDetails() + "- -" + dept;
	}
}
public class Inherit {
public static void main(String[] args) {
	Emp e = new Emp(55);
	System.out.println(e.getDetails());
	
	Manager m = new Manager();
	System.out.println(m.getDetails());
}
}
