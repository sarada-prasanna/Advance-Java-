package com.file;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SerealizationEx 
{
	public static void main(String[] args) 
	{
		File file = new File("C:\\Users\\Sarada prasanna\\OneDrive\\Desktop\\java programm\\file1.txt");
		try 
		{
			FileOutputStream fio = new FileOutputStream(file);
			try (ObjectOutputStream oos = new ObjectOutputStream(fio)) {
				Student student = new Student();
				student.setId(10);
				student.setName("gudu");
				student.setAge(20);
				student.setEmail("gudu@gmail.com");
				student.setPassword("gudu760");
				student.setMobile(760984);
				oos.writeObject(student);
			}
			System.out.println("Serilazation done");
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}

}
