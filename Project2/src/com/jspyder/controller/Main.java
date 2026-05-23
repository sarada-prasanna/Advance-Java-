package com.jspyder.controller;

import java.util.Scanner;

import com.jspyder.dao.DataBaseOperation;
import com.jspyder.dto.Employee;

public class Main
{
	public static void main(String[] args)
	{
		System.out.println("---------------------------HOME PAGE----------------------");
		Employee employee = new Employee();
		Scanner scanner = new Scanner(System.in);
		int id = 0;

		DataBaseOperation dataBaseOperation = new DataBaseOperation();
		try
		{
			boolean continueTheProgram = true;
			do 
			{
				System.out.println("==========================================");
				System.out.println("    Press-1  Insert Employee             :");
				System.out.println("    Press-2  Fetch Employee By Id        :");
				System.out.println("    Press-3  Fetch All                   :");
				System.out.println("    Press-4  Update Employee             :");
				System.out.println("    Press-5  Delete Employees By Id      :");
				System.out.println("    Press-6  Stop/Exist the Program      :");
				System.out.println("    Press-7  Choose Your Choices         :");
				System.out.println("==========================================");
				
				int option = scanner.nextInt();
				scanner.nextLine();
				
				switch(option)
				{
				      case 1:
				    	  System.out.println("You chose Insert Employee : ");
				    	  employee.insertData(scanner);
				    	  dataBaseOperation.insertEmployee(employee);
				    	  System.out.println("Insert Employee");
				    	  break;
				    	  
				      case 2:
				    	  System.out.println("You chose Fetch Employee By Id ");
				    	  System.out.println("Enter id to be fetch Data");
				    	  id = scanner.nextInt();scanner.nextLine();
				    	  Employee employee2 =dataBaseOperation.fetchEmployeeById(id);
				    	  dataBaseOperation.fetchEmployeeDetails(employee2);
						  break;
						
						
				      case 3:
				    	  System.out.println("You chose Fetch All ");
				    	  dataBaseOperation.fetchAllDataFromEmployee();
				    	  System.out.println("fetch All");
				    	  break;
				    	  
				      case 4:
				    	  System.out.println("You chose Update Employee");
				    	  System.out.print("Enter id to be updated :");
				    	  id = scanner.nextInt();scanner.nextLine();
				    	  employee.upDate(scanner);
				    	  dataBaseOperation.updateEmployee(id, employee);
				    	  System.out.println("Update Emplouyee");
				    	  break;
				    	  
				      case 5:
				    	  System.out.println("You chose Delete Employee By Id");
				    	  System.out.print("Enter id to delete data : ");
				    	  id = scanner.nextInt();scanner.nextLine();
				    	  dataBaseOperation.deleteEmployee(id);
				    	  System.out.println("Delete Employees By Id");
				    	  break;
				    	  
				      case 6:
				    	  continueTheProgram = false;
				    	  System.out.println("stop program");
				    	  break;
				      default:
				    	  System.out.println("Invalid choices");
					
				    System.out.println("Do you want to continue program,if yes then chose an option :");
				}
			} 
			while(continueTheProgram);
			
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		scanner.close();
		
	}

}
