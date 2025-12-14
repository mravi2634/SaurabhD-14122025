package hafiz_Java;

public class Hf44Polymorphism {
	/* Polymorphism is also called as method overiding or method overloading, using of method in different ways
	 * Using of method or constructor in different ways */
	int r;
	int l;
	int b;
	double area;
	
	Hf44Polymorphism (int rad)
	{
		r =rad;
		area = 3.14*r*r;
		
	}
	
	Hf44Polymorphism (int len,int bre)
	{
		l=len;
		b = bre;
		area = l*b;
		
	}
	void displayArea()
	{
		if (area == (int) area) //type casting to print decimal and non decimal values
		{
			System.out.println((int)area); 
		}
		else
		{
			System.out.println(area);
		}
		
	}
	

}
