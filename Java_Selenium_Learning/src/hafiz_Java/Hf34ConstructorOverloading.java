package hafiz_Java;

public class Hf34ConstructorOverloading {
	int EmpId;
	String EmpName;
	double Salary;
	int Age;
	
	Hf34ConstructorOverloading(int Id, String Name, double S)
	{
		EmpId = Id;
		EmpName = Name;
		Salary = S;
	}
	Hf34ConstructorOverloading(int Id, String Name, double S, int A)
	{
		EmpId = Id;
		EmpName = Name;
		Salary = S;
		Age = A;
	}
	void DisplayDetails()
	{
		System.out.println("Deatils of Employee "+"ID "+EmpId+" ,Name "+EmpName+" ,Salary "+Salary+" ,Age "+Age);
	}

}
