package com.file;

import java.io.File;

public class Test1
{
	public static void main(String[] args) 
	{
		File file = new File("C:\\Users\\Sarada prasanna\\OneDrive\\Desktop\\java programm\\file1.txt");
		try
		{
			boolean isCreate = file.createNewFile();
			if(isCreate)
			{
				System.out.println("File is create : ");
			}
			else 
			{
				System.out.println("File is not created : ");
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
