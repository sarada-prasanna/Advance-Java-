package com.pack;

public class Employee 
{
	int id;
	String EmpName;
	float salary;
	void insert(int i,String n,int s)
	{
		id = i;
		EmpName = n;
		salary = s;
	}
	void display()
	{
		System.out.println("Employee Name : "+EmpName);
		System.out.println("Employee id : "+id);
		System.out.println("Employee salary : "+salary);
	}
	public static void main(String[] args)
	{
		Employee e1 = new Employee();
		e1.insert(102, "sarada", 20000);
		e1.display();
		System.out.println("Main methode finish : ");
	}
}
