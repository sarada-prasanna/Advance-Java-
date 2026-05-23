package com.file;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DesirializationEx 
{
	public static void main(String[] args) {
		File file = new File("C:\\Users\\Sarada prasanna\\OneDrive\\Desktop\\java programm\\file1.txt");
		try 
		{
			FileInputStream fileInputStream = new FileInputStream(file);
			try (ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream)) {
				Object ref = objectInputStream.readObject();
				Student std = (Student)ref;
				System.out.println(std.getAge());
			}
		} 
		catch (Exception e) 
		{
			// TODO: handle exception
			e.printStackTrace();
		}
	}

}
