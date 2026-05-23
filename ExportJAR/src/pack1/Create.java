package pack1;

public class Create 
{
	public  void count(int n)
    {
        int count = 0;
        while(n>0)
        {
            n = n/10;
            count++;
        }
        System.out.println("The digits are presents in the number : "+count);
    }
}
