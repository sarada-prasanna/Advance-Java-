package sort.student;

import java.util.TreeSet;

class Student2 implements Comparable<Student2>
{
	
	int id;
	String name;
	int marks;
	public Student2(int id,String name,int marks)
	{
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

	@Override
	public int compareTo(Student2 o) 
	{
		int compareLength = Integer.compare(this.name.length(),o.name.length());
		if(compareLength==0)
		{
			return this.name.compareTo(o.name);
		}
		else 
		{
			return  compareLength;
		}
	}
	
}
public class SortStudentByLength2
{
	public static void main(String[] args) 
	{
		TreeSet<Student2> ts = new TreeSet<>();
		ts.add(new Student2(1,"sarada", 56));
		ts.add(new Student2(2, "jayanta", 60));
		ts.add(new Student2(3, "Kamaljeet", 65));
		ts.add(new Student2(4, "adarsh", 70));
		ts.add(new Student2(5, "rakesh", 68));
		
		for(Student2 s1 : ts)
		{
			System.out.println("id "+s1.id+" Name : "+s1.name+" marks "+s1.marks);
		}
		
	}
}
