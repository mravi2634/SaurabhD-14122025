package hafiz_Java;

public class Hf33ConstructorsMain {

	public static void main(String[] args) {
		Hf33Constructors obj = new Hf33Constructors(30,40);
		Hf33Constructors obj1 = new Hf33Constructors(60,70);
		Hf33Constructors obj2 = new Hf33Constructors(3,4);
		obj.Area(); // As area is different method calling using object, for constructor this is not required
		obj1.Area();
		obj2.Area();

	}

}
