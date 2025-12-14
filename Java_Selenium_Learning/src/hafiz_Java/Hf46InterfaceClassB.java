package hafiz_Java;

public class Hf46InterfaceClassB implements Hf46Interface{
	public double area(int r)
	{
		double result = 4*pi*r*r;
		System.out.println("Area of Square "+result);
		return result;
	}

}
