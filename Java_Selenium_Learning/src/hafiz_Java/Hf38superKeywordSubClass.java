package hafiz_Java;

public class Hf38superKeywordSubClass extends Hf38superKeywordSuperClass{
	int speed = 100;
	
	void display()
	{
		System.out.println(super.speed);
/* If same variable is initialized in multiple classes and we need need to print value assigned to parent class
 * instead of child class, this we call parent class variable using super keyword, If we don't use super keyword
 * Program will run but it will print value of class variable for which object is created 
| Use of `super`   | Why needed?                        |
| ---------------- | ---------------------------------- |
| `super()`        | Explicitly call parent constructor |
| `super(args)`    | Call specific parent constructor   |
| `super.variable` | Access parent variable             |
| `super.method()` | Access parent method               | */	
		
	}

}
