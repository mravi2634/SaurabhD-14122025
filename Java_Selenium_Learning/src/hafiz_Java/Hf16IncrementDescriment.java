//increment & decrement 
// ++ increment operator, -- decrement operator
// i++ post increment, ++i pre increment
// i-- post decrement, ++i pre decrement


package hafiz_Java;

public class Hf16IncrementDescriment {

	public static void main(String[] args) {
		int x =5;
		int a =5;
		x++;
		System.out.println(x);
		int y=x++; // In post increment first use and then change as it is assigned to another variable
		System.out.println(y);
		System.out.println(x); // already used so incremented now
		
		int z = ++x;
		System.out.println(z); // In pre incremented first change and then use 
		System.out.println(x); // already changed so print latest
		
		a--;
		System.out.println(a);
		int b= a--;// In post decrement first use and then change as it is assigned to another variable
		System.out.println(b); 
		System.out.println(a);// already used so decremented now
		
		int c = --a;
		System.out.println(c); // In pre decremented first change and then use 
		System.out.println(a);// already changed so print latest
	}

}
