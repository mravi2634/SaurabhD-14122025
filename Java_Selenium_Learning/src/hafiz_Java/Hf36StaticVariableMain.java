package hafiz_Java;

public class Hf36StaticVariableMain {

	public static void main(String[] args) {
		Hf36StaticVariable obj1 = new Hf36StaticVariable (123,"Ravi");
		Hf36StaticVariable obj2 = new Hf36StaticVariable (234,"Teja");
		// No need to initialize value for static variable in constructor for company name
		obj1.EmpDetails();
		obj2.EmpDetails();
	}
}
