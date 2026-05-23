package sort.student;

import java.util.TreeSet;

public class Test2 
{
	public static void main(String[] args)
	{
		TreeSet<Student> ts = new TreeSet<>();
		ts.add(new Student(1, "dinga", 34));
		ts.add(new Student(2, "ball", 25));
		ts.add(new Student(3, "apple", 90));
		ts.add(new Student(1, "cat", 99));
		ts.add(new Student(1, "dog", 75));
		System.out.println(ts);
		
		TreeSet<Student> ts2 = new TreeSet<>(new StudentNameComparator());
		ts2.add(new Student(1, "dinga", 34));
		ts2.add(new Student(2, "ball", 25));
		ts2.add(new Student(3, "apple", 90));
		ts2.add(new Student(1, "cat", 99));
		ts2.add(new Student(1, "dog", 75));
		System.out.println(ts2);
		
		TreeSet<Student> ts3=new TreeSet<>((o1,o2)->o1.name.compareTo(o2.name));
		ts3.add(new Student(1, "dinga", 34));
		ts3.add(new Student(2, "ball", 25));
		ts3.add(new Student(3, "apple", 90));
		ts3.add(new Student(1, "cat", 99));
		ts3.add(new Student(1, "dog", 75));
		System.out.println(ts3);
		
		
	}

}
