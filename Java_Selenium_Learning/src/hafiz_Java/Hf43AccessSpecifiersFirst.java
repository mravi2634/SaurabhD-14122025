package hafiz_Java;

public class Hf43AccessSpecifiersFirst {
	
	private int i = 10; //within same class
	protected int j = 20; //within same package and to different package through inheritance (extends)
	// Protected can't be applied on class. (works on Variable, method & constructor)
	int k = 30; // Only within same package
	public int l = 40; // can be accessed anywhere
	public void display1()
	{
		System.out.println(i);
		System.out.println(j);
		System.out.println(k);
		System.out.println(l);
	}
}
