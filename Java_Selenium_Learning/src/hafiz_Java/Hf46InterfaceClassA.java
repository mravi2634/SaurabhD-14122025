package hafiz_Java;

public class Hf46InterfaceClassA implements Hf46Interface {
	public double area(int r)
	{
		double result = pi*r*r;
		System.out.println("Area of circle "+result);
		return result;
	}

}
