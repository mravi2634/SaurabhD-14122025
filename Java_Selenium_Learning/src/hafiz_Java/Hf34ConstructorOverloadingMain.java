package hafiz_Java;

public class Hf34ConstructorOverloadingMain {

	public static void main(String[] args) {
		Hf34ConstructorOverloading obj = new Hf34ConstructorOverloading(470,"Ravi",12.12);
		Hf34ConstructorOverloading obj1 = new Hf34ConstructorOverloading(471,"Teja",10.11,25);
		obj.DisplayDetails(); 
//As we have only one method for printing details, if parameter value does not exit, it will print as 0. Age does not exist here
		obj1.DisplayDetails();

	}

}
