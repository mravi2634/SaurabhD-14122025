package hafiz_Java;

public class Hf36StaticMethodMain {

	public static void main(String[] args) {
		Hf36StaticMethod.UpdateCollegeName(); //Static Method we can call without object
		
		Hf36StaticMethod obj1 = new Hf36StaticMethod(123,"Ravi");
		Hf36StaticMethod obj2 = new Hf36StaticMethod(123,"Ravi");
		
		obj1.PrintStudentDetails();
		obj2.PrintStudentDetails();
	}
}
