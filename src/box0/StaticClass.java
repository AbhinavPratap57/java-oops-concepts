package box0;

public class StaticClass {
	static int s = 13; // Static Global Variable
	static String str;

	static void staticMethod() { // Static Method
		System.out.println("Static Method");
	}

	public static void main(String[] args) {
		System.out.println("Code parform by-----ABHINAV PRATAP");

		System.out.println("Main Start");
		int l = 14; // Local Variable
		System.out.println("Local Variable = " + l);

		System.out.println("Static Global Variable= " + s);// same class static variable
		System.out.println("Static Global Variable= " + str);// same class static variable
		staticMethod(); // same class static method

		System.out.println("Non-Static Global Variable= " + new NonStatic().a);// another Source file file non-static var
		System.out.println("Non-Static Global Variable= " + new NonStatic().str);// another Source file file non-static var
		new NonStatic().nonstatic(); // another Source file file non-static method
		System.out.println("Main End");
	}
}
