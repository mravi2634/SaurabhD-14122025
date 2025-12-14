package hafiz_Java;

public class Hf48ExceptionHandling2 
{
	void arryEx()
	{
		int a[] = new int[5];
		try
		{
			for (int i =0;i<10;i++)
			{
				a[i]=i;
			}
		}
			catch(Exception e)
			{
				System.out.println("The exception is "+e);
			}
	}
}
