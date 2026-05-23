package pack2;

import com.jspyder.pak1.Employee;
import com.jspyder.pak2.Laptop;

public class Main 
{
	public static void main(String[] args) {
		 Employee employee  = new Employee();
	     employee.setId(10); 
	     employee.setName("gudu");
	     System.out.println(employee.getId());
	     System.out.println(employee.getName());
	     
	     Laptop laptop = new Laptop();
	     laptop.setLaptopName("hp");
	     laptop.setPrice(50000);
	     System.out.println(laptop.getLaptopName());
	     System.out.println(laptop.getPrice());
	}
}
