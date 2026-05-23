package com.multithreading;

public class Demo2 
{
	public synchronized void m2(Demo1 d)
	{
		System.out.println("Demo2 m1() methode is started : ");
		d.display2();
		System.out.println("Demo2 execution completed:");
	}
	public synchronized void display1()
	{
		System.out.println("demo2 is displayed : ");
	}

}
