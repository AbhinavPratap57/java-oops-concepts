package box0;

public class OppsBasic {
	static int a = 340; // Static global variable
	int b = 123; // Non-Static global variable
	
	static void dance() { //Static Method
		System.out.println("Static Method..");	
	}
	 void  music() { //Non-Static Method
		System.out.println("Non-Static Method..");	
	}
	public static void main(String[] args) {
		int a = 23; // Local Variable
		System.out.println("Local Veriable"+a);	
		dance();
		
	}

}
