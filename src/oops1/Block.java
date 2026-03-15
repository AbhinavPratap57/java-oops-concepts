package oops1;

public class Block {
	static String colour; // Static Variable
	static int price; // Static Variable
	String name; // Non- Static Variable
	int num; // Non- Static Variable
	static { // Static Block-1
		colour = "Red"; // Static Variable
		price = 60; // Static Variable
		System.out.println("Static Block 1 ");
	}
	{ // Non-Static Block-1
		colour = "Blue";
		price = 70;
		System.out.println("Non-Static Block-1");
	}
	{ // Non-Static Block-2
		name = "Abhinav";
		price=50;              
		System.out.println("Non-Static Block-2");
	}
	Block() {  //Constructor
		colour = "Yellow";
		price = 90;
		System.out.println("Constructor");
	}
	public static void main(String[] args) {
		System.out.println("Main Start");
		Block b1 = new Block();
		System.out.println(b1.colour);
		System.out.println(b1.price);
		System.out.println(b1.name);
		System.out.println("Main End");

	}

}
