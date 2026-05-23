package com.multithreading;

public class FirstMultiThreading 
{
	public static void main(String[] args) 
	{
		Thread curThread = Thread.currentThread();
		System.out.println(curThread.getName());
		curThread.setName("sarada");
		System.out.println(curThread.getName());
		System.out.println(10/0);
		
	}

}
