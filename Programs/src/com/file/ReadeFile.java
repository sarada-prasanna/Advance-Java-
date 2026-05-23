package com.file;

import java.io.File;
import java.io.FileInputStream;

public class ReadeFile 
{
	public static void main(String[] args)
	{
		File file = new File("C:\\Users\\Sarada prasanna\\OneDrive\\Desktop\\java programm\\file1.txt");
		if(file.exists())
		{
			try (FileInputStream fio = new FileInputStream(file))
			{
				int n = fio.read();
				while(n!=-1)
				{
					System.out.println((char)n);
					n = fio.read();
				}
			}	
			catch(Exception e)
			{
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		else 
		{
			System.out.println("File missing ");
		}
	}

}
