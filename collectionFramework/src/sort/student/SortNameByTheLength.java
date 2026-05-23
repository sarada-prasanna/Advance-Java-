package sort.student;

import java.util.TreeSet;

class MyStudent implements Comparable<MyStudent>
{
	int id;
	String name;
	int marks;
	public MyStudent(int id,String name,int marks)
	{
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	@Override
	public int compareTo(MyStudent o) 
	{
		int lengthCompare = Integer.compare(this.name.length(),o.name.length());
		if(lengthCompare==0)
		{
			return this.name.compareTo(o.name);
		}
		else 
		{
			return lengthCompare;
		}
	}
	
}
public class SortNameByTheLength
{
	public static void main(String[] args) 
	{
		TreeSet<MyStudent> ts = new TreeSet<>();
		ts.add(new MyStudent(1, "dinga", 34));
		ts.add(new MyStudent(2, "ball", 25));
		ts.add(new MyStudent(3, "apple", 90));
		ts.add(new MyStudent(4, "cat", 99));
		ts.add(new MyStudent(5, "dog", 75));
		
		for(MyStudent s : ts)
		{
			System.out.println("id "+s.id+" Name : "+s.name+" marks "+s.marks);
		}
		
	}

}
