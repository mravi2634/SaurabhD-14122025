package hafiz_Java;

public class Hf39superKeywordWithMethodChildClass extends Hf39superKeywordWithMethodSuperClass {
	void message()
	{
		System.out.println("Child class message");
	}
	void displayDetails()
	{
		message();
		super.message(); // to Display parent class method details
	}

}
