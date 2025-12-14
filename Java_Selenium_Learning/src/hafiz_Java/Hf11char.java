package hafiz_Java;

public class Hf11char {

	public static void main(String[] args) {
	char a = 'a';
	char b = (char)(a+1);
	int c = 67;
	char d = (char)c;
	char e ='E';
	int f = (int) e;
	
	//character a will be printed
	System.out.println("Ans = "+a);

	// character +1 will print as a1
	System.out.println("Ans = "+a+1);
	
	// unicode of b is 78 and a is 77, concadination means adding of characters
	System.out.println("Ans = "+b);
	
	//type casting of integer into character and printing ASCII characters
	System.out.println("Ans = "+d);
	
	//type casting of integer into character and printing ASCII characters
	System.out.println("Ans = "+f);
		
	//escape characters of tab
	System.out.println("Ans=\t" +a);
	
	//escape characters of backspace (in eclipse backspace will print some special characters)
	System.out.println("Ans=\b" +a);
	}

}
 