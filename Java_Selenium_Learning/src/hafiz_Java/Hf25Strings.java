package hafiz_Java;

public class Hf25Strings {

	public static void main(String[] args) {
		String a = "This is String variable"; //basic
		System.out.println(a);
		
		//or
		
		String b = "String Variable " + "Joining"; // joining two strings
		System.out.println(b);
		//or
		
		String c = new String ("This is new String variable");	// allocation memory to variable use 'new' operator
		System.out.println(c);
		//or
		
		char ch[] = {'a','e','i','o','u'}; //storing one string in another
		String st1 = new String(ch);
		String st2 = new String (st1);
		System.out.println(ch);
		System.out.println(st1);
		System.out.println(st2);
		//or
		
		String d = "This is used for checking string length";
		int len=d.length(); // This is used to check string length
		System.out.println("String length = "+len);
		
	}

}
