package com.file;

import java.io.File;
import java.io.FileOutputStream;

public class WriteFile
{
	public static void main(String[] args)
	{
		try 
		{
			File file = new File("C:\\Users\\Sarada prasanna\\OneDrive\\Desktop\\java programm\\file1.txt");
			try (FileOutputStream fos = new FileOutputStream(file)) 
			{
				String string = "Happy holi";
				byte[] b = string.getBytes();
				fos.write(b);
			}
 		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}
}