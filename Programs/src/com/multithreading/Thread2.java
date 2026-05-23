package com.multithreading;

public class Thread2 extends Thread
{
	Demo1 demo1;
	Demo2 demo2;
	public Thread2(Demo1 demo1,Demo2 demo2)
	{
		this.demo1 = demo1;
		this.demo1 = demo1;
	}
	@Override
	public void run()
	{
		demo2.m2(demo1);
	}

}
