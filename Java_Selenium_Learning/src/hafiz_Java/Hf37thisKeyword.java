package hafiz_Java;

public class Hf37thisKeyword {
	int id;
	String name;
	
	Hf37thisKeyword(int id, String name)
	{
		this.id=id;
		this.name=name;
	/* if the instance variable (class variable) and method arguments declaration is same then 'this' keyword is used
	* If 'this' keyword is used, constructor will story value(from main method) in instance variable instead of 
	* local variable (method arguments) */
	}
	void displayDetails()
	{
		System.out.println(id+" "+name);
	}

}
