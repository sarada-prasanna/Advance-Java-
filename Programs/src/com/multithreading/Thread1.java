package com.multithreading;

public class Thread1 extends Thread
{
	Demo1 demo1;
	Demo2 demo2;
	public Thread1(Demo1 demo1,Demo2 demo2)
	{
		this.demo1 = demo1;
		this.demo2 = demo2;
	}
	@Override
	public void run()
	{
		demo1.m1(demo2);
	}
}
