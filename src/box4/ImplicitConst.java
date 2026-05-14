package box4;

class Dadaji {
	Dadaji() {
		System.out.println("Inside the Dadaji Constructor");
	}
}

class Virendra extends Dadaji {
	Virendra() {
		System.out.println("Inside the Virendra Constructor");
	}
}

class Anvi extends Virendra {
	Anvi() {
		System.out.println("Inside the Anvi Constructor");

	}
}

public class ImplicitConst {

	public static void main(String[] args) {
		System.out.println("----------Implicit Constructor------------");
		System.out.println("Main Start");
		System.out.println("____________________");
		Anvi a1=new Anvi();
		System.out.println("____________________");

		Virendra v1=new Virendra();
		System.out.println("____________________");

		Dadaji d1=new Dadaji();
		System.out.println("Main End ");

	}

}
