package hafiz_Java;

public class Hf36StaticMethod {
	static String College = "KMT";
	int StudentID;
	String StudentName;
	
	static void UpdateCollegeName()
	{
		College = "New_KMT";
	}
	// Even college name is static variable, this static method will override static variable
	
	Hf36StaticMethod(int ID,String Name)
	{
		StudentID=ID;
		StudentName=Name;
	}
	void PrintStudentDetails()
	{
		System.out.println(StudentID+" "+StudentName+" "+College);
	}

}
