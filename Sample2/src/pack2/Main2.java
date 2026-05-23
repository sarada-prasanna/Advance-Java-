package pack2;

import com.jspyder.pak1.Employee;
import com.jspyder.pak2.Laptop;

public class Main2 
{
	public static void main(String[] args)
	{
		Laptop laptop = new Laptop();
		laptop.setLaptopName("hp pavilion");
		laptop.setPrice(50000);
		System.out.println(laptop.getLaptopName());
		System.out.println(laptop.getPrice());
		
		Employee employee = new Employee();
		employee.setId(10);
		employee.setName("gudu");
		System.out.println(employee.getId());
		System.out.println(employee.getName());
	}
}
