package hafiz_Java;

public class Hf12ShortLongByteInt {
	
	public static void main (String args[])
			{
				int a = 300;
				System.out.println("int datatype "+a);
				
				short b,c,d;
				c=100;
				d=400;
				b=(short)(c+d);
	//if we use '+' operator in java it will automatically get converted into int data type, so we are type casting into short again
				System.out.println("short datatype "+b);
				
				long e=123456789012345L;
				// For Long data type we provide L in the end
				System.out.println("Long Datatype "+e);
				
				byte f;
				f=(byte)c;
				System.out.println("Byte Datatype "+f);	
		
			}

}
