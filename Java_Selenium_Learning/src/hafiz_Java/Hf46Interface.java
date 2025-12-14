/* Interface syntax
 	interface InterfaceName {
    // abstract methods (no body)
    returnType method1();
    returnType method2();

    // variables in interface are public, static, and final by default
    int MY_CONSTANT = 10;
}

class ClassName implements InterfaceName {
    // provide implementation for all interface methods
    public returnType method1() {
        // body
    }

    public returnType method2() {
        // body
    }
} */

package hafiz_Java;

public interface Hf46Interface {
	double area(int r);
	double pi = 3.14; // This will be final across methods
}
