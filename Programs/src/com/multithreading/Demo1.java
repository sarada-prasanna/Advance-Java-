package com.multithreading;

public class Demo1 
{
	public synchronized void m1(Demo2 d)
	{
		System.out.println("Demo 1 is executed");
		d.display1();
		System.out.println("Demo1 execution completed:");
	}
	public synchronized void display2()
	{
		System.out.println("demo1 is displayed ");
	}
}
