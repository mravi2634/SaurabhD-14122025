package hafiz_Java;

public class Hf31ClassMethodObjectMain {

	public static void main(String[] args) {
		Hf31ClassMethodObject obj = new Hf31ClassMethodObject();
		obj.a = 35;
		obj.b = 45;
		int Result = obj.findsum();
		System.out.println("Sum of a & b is "+Result);
		System.out.println("Alternate way: Sum of a & b is "+obj.findsum()); // we can also write this way

	}

}
