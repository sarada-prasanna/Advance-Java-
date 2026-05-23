package sort.student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test1 
{
	public static void main(String[] args) 
	{
		List<Student> list = new ArrayList<>();
		list.add(new Student(1, "dinga", 34));
		list.add(new Student(2, "ball", 25));
		list.add(new Student(3, "apple", 90));
		list.add(new Student(1, "cat", 99));
		list.add(new Student(1, "dog", 75));
		
		Collections.sort(list);
		System.out.println(list);
		
		Collections.sort(list,new StudentMarksComparator());
		System.out.println(list);
		
		Collections.sort(list,new StudentNameComparator());
		System.out.println(list);

	}

}
