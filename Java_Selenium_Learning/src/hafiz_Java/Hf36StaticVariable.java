package hafiz_Java;

public class Hf36StaticVariable {
	int EmpID;
	String EmpName;
	static String Company = "SOTI";
	// As company name is common for all employees we kept it as static
	
	Hf36StaticVariable (int ID,String Name)
	{
		EmpID = ID;
		EmpName = Name;
	}
	void EmpDetails()
	{
		System.out.println(EmpID+" "+EmpName+" "+Company);
	}
}
