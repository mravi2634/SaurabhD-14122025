// To access private fields using public menthods we use Encapsulation
// These public method are called getter & setter
/* syntax
 private dataType variableName;
 public dataType getVariableName() {
    return variableName;}
public void setVariableName(dataType value) {
    this.variableName = value;} (this keyword only is required when class varaible and constructor varaible is same */
package hafiz_Java;

public class Hf45Encapsulation {
	private String Name;
	private int Age;
	public void setName(String name)
	{
		Name = name;
		//this.Name = Name (if instance variable and local varaible are same)
	}
	public String getName()
	{
		return Name;
	}
	public void setAge(int age)
	{
		Age=age;
		//this.Age = Age (if instance variable and local varaible are same)
	}
	public int getAge()
	{
		return Age;
	}

}
