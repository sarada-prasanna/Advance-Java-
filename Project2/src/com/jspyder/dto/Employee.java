package com.jspyder.dto;

import java.util.Scanner;

public class Employee 
{
	private int id;
	
	private String name;
	
	private int age;
	
	private long mobile;
	
	private String email;
	
	private String password;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public long getMobile() {
		return mobile;
	}

	public void setMobile(long mobile) {
		this.mobile = mobile;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	public void insertData(Scanner scanner)
	{
		System.out.print("Enter employee name : ");
		String name = scanner.next();
		System.out.print("Enter employee age : ");
		int age=scanner.nextInt();
		System.out.print("Enter employee mobile no. : ");
		long mobile = scanner.nextLong();
		scanner.nextLine();
		System.out.print("Enter emplyee email : ");
		String email = scanner.next();
		System.out.print("Enter password :");
		String password = scanner.next();
		
		setName(name);
		setAge(age);
		setMobile(mobile);
		setEmail(email);
        setPassword(password);
	}
	public void upDate(Scanner scanner)
	{
		System.out.print("Enter employee name : ");
		String name = scanner.next();
		System.out.print("Enter employee age : ");
		int age=scanner.nextInt();
		System.out.print("Enter employee mobile no. : ");
		long mobile = scanner.nextLong();
		scanner.nextLine();
		System.out.print("Enter emplyee email : ");
		String email = scanner.next();
		System.out.print("Enter password :");
		String password = scanner.next();
		
		setName(name);
		setAge(age);
		setMobile(mobile);
		setEmail(email);
        setPassword(password);
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", mobile=" + mobile + ", email=" + email
				+ ", password=" + password + "]";
	}
	

}
