package hafiz_Java;

public class Hf16OperatorPresidence {

	public static void main(String[] args) {
	int a=5,b=4,c=6,d=3,e=1,f=3,g,h;
	g=a+b*c-d/e%f;
	// '* / %' are evaluated before '+ -'
	// Operators of the same level are evaluated left to right (left-associative)
	System.out.println("Operators without brackets = "+g);
	// if anything is in brackets, brackets one will take effect first then above order will come in picture
	h=(a+b)*(c-d)/(e%f);
	System.out.println("Operators without brackets = "+h);
	}

}
