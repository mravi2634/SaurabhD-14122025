package hafiz_Java;

public class Hf23BreakContinue 
{

	public static void main(String[] args) 
	{
		//break is used to break any condition, already explained in switch program
		for (int i=1;i<=10;i++)
		{
		if (i==4) // when i is 5, it will not print the statement and will skip it and proceed to next condition
			{
				System.out.println("skipping "+i);
				continue;
			}
		System.out.println(i);
		}
	}
}

