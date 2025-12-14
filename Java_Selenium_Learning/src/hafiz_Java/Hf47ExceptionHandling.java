/* Exception handling syntax
 * try {

    // Code that may throw an exception
} 
catch(ExceptionType e) {
    // Code to handle the exception
}
*/
// Adding finally
/*
 try {
    // Risky code
}
catch(ExceptionType e) {
    // Exception handling code
}
finally {
    // Always executes (whether exception occurs or not)
}
 */
//Multiple catch blocks
/*
 try {
    // Risky code
}
catch(ArithmeticException e) {
    // Handles arithmetic errors
}
catch(ArrayIndexOutOfBoundsException e) {
    // Handles array errors
}
catch(Exception e) {
    // Handles all other exceptions
}
 */


package hafiz_Java;

public class Hf47ExceptionHandling { 
	void divide() {
		int a =10;
		int b = 0;
		int c;
		try {
			c=b/0;
		}
		catch(Exception e)
		{
			System.out.println("My exception is "+e);
		}
	}

}
