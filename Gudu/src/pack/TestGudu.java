package pack;

public class TestGudu 
{
	public  int count(int n)
    {
        int count = 0;
        while(n>0)
        {
            n = n/10;
            count++;
        }
        return count;
    }
}
