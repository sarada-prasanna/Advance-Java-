package com.jspyder.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.jspyder.dto.Employee;

public class DataBaseOperation
{
	private Connection connection = null;
	private java.sql.PreparedStatement pst = null;
	public DataBaseOperation()
	{
		try 
		{
			//load and register the driver.
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Establish the connection
			connection = DriverManager.
					getConnection("jdbc:mysql://localhost:3306/assignment3","root","root");
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	public void insertEmployee(Employee employee)
	{
		try
		{
			//Create a platform
			pst = connection.
					prepareStatement("insert into employee(name,age,mobile,email,password) values(?,?,?,?,?)");
			//set user details
			pst.setString(1, employee.getName());
			pst.setInt(2, employee.getAge());
			pst.setLong(3, employee.getMobile());
			pst.setString(4, employee.getEmail());
			pst.setString(5, employee.getPassword());
			//Execute query
			int row = pst.executeUpdate();
			System.out.println(row+" number of rows inserted : ");
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	public Employee fetchEmployeeById(int id)
	{
		try 
		{
			//Create a statement
			pst = connection.prepareStatement("select * from employee where id=?");
			pst.setInt(1, id);
			ResultSet rst = pst.executeQuery();
			Employee employee = null;
			if(rst.next())
			{
				employee = new Employee();	
				employee.setName(rst.getString("name"));
				employee.setAge(rst.getInt("age"));
				employee.setMobile(rst.getLong("mobile"));
				employee.setEmail(rst.getString("email"));
				employee.setPassword(rst.getString("password"));
			}
			return employee;
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
	public void fetchEmployeeDetails(Employee employee2)
	{
		if(employee2!=null)
		{
			System.out.println("Employee Name      : "+employee2.getName());
			System.out.println("Employee age       : "+employee2.getAge());
			System.out.println("Employee mobile no : "+employee2.getMobile());
			System.out.println("Employee email     : "+employee2.getEmail());
			System.out.println("Employee password  : "+employee2.getPassword());
			System.out.println("----------------------------------");
		}
	}
	public List<Employee> fetchAllDataFromEmployee()
	{
		List<Employee> employees = new ArrayList<>();
		try 
		{
			//Create a statement 
			java.sql.PreparedStatement pst = connection.prepareStatement("select * from employee");
			ResultSet resultSet = pst.executeQuery();
			while(resultSet.next())
			{
				employees.add(new Employee());
				System.out.println("Employee Name      : "+resultSet.getString("name"));
				System.out.println("Employee age       : "+resultSet.getInt("age"));
				System.out.println("Employee mobile no : "+resultSet.getLong("mobile"));
				System.out.println("Employee email     : "+resultSet.getString("email"));
				System.out.println("Employee password  : "+resultSet.getString("password"));
				System.out.println("----------------------------------");
			}
		} 
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return employees;
	}
	public void updateEmployee(int id,Employee updateEmployee)
	{
		try 
		{
			// create a statement 
			pst = connection.prepareStatement("update employee set name=?,age=?,mobile=?,email=?,password=?");
			//set value
			pst.setString(1, updateEmployee.getName());
			pst.setInt(2, updateEmployee.getAge());
			pst.setLong(3, updateEmployee.getMobile());
			pst.setString(4, updateEmployee.getEmail());
			pst.setString(5, updateEmployee.getPassword());
			int row = pst.executeUpdate();
			System.out.println(row+" number of row is updated");
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	public void deleteEmployee(int id)
	{
		try
		{
			//create a statement
			pst = connection.prepareStatement("delete from employee where id=?");
			pst.setInt(1, id);
			int row = pst.executeUpdate();
			System.out.println(row+" number of rows deleted : ");
			
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	public void closeConnection()
	{
		try 
		{
			if(pst!=null)
			{
				pst.close();
				System.out.println("Prepared Statement Closed :");
			}
			if(connection!=null)
			{
				connection.close();
				System.out.println("Connection closed : ");
			}
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
}

