package com.multithreading;

public class MainMethode 
{
	public static void main(String[] args) 
	{
		Demo1 demo1 = new Demo1();
		Demo2 demo2 = new Demo2();
		
		Thread1 t1 = new Thread1(demo1,demo2);
		Thread2 t2 = new Thread2(demo1, demo2);
		
		t1.start();
		t2.start();
		System.out.println("Main methode is completed : ");
		
		
	}

}
