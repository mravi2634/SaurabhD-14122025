package hafiz_Java;

public class Hf40finalKeywordParentClass {
	final int i =10;
	void message()
	{
		int i=20;
		System.out.println(i);
	}
	final void run()
	{
		System.out.println("Final Method Parent class");
	}
	/* same can be used for final class as well, if we are inheriting
	 * Final used word will not allow to run the program error will come, if we try to override it.*/
}
