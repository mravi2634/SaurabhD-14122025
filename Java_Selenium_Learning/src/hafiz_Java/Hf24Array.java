// If we are not sure how many variables that needs to be initialized of same data type, we use array.

package hafiz_Java;

public class Hf24Array {

	public static void main(String[] args) { 
		int a[]= {1,2,3,4,5}; // array size way of declaring
		for (int i=0;i<a[2];i++) //we can give in this way as well for it will print until a[2] length only.
		{
			System.out.println(a[i]);
		}
		System.out.println("----------------------------------");
		for (int i=0;i<a.length;i++) //to know the length of array we use 'variable.length' as syntax
		{
			System.out.println(a[i]); 
		}
		System.out.println("----------------------------------");
		int b[] = new int[5]; // array size 1 more way of declaring
			//b[0]=2;
		b[1]=3;
		b[2]=5;
		b[3]=7;
		b[4]=9;
		for (int i=1;i<b.length;i++)
		{
			System.out.println(b[i]); 
		}
	}

}
