package hafiz_Java;

public class Hf45EncapsulationMain {

	public static void main(String[] args) {
		Hf45Encapsulation obj1 = new Hf45Encapsulation();
		Hf45Encapsulation obj2 = new Hf45Encapsulation();
		obj1.setName("Ravi");
		obj2.setAge(35);
		System.out.println("Name is "+obj1.getName());
		System.out.println("Age is "+obj2.getAge());
	}

}
