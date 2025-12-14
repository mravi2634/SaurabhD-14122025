package hafiz_Java;

public class Hf33Constructors {
	
	int length;
	int breadth;
	Hf33Constructors(int L, int B)
	{
		length = L;
		breadth = B;
	}
	void Area()
	{
		System.out.println("Area of rectangle is "+(length*breadth));
	}
}
/* constructors are always public
 * return type is not required for constructors
 * Class name and method name is same
 * not need to call method using object in constructor
 * Default constructor which is created automatically while creating object will call method
 * Multiple objects should be created to pass different parameters of single constructor
 * In method Single object is fine but method should be called multiple times using that object if parameters values are different 
 * Refer Hf30 if above point is unclear about method*/

