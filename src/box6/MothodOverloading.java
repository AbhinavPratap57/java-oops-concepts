package box6;

public class MothodOverloading {
	void dance() {
		System.out.println("Bhagada");
	}

	void dance(int a) {
		System.out.println("Hip hop");
	}

	void dance(char ch) {
		System.out.println("classicaL DANCE");
	}

	void dance(String s) {
		System.out.println("garba Dandiya");
	}

	void dance(int a, double b) {
		System.out.println("Gnapti dance");
	}

	void dance(double d, int i) {
		System.out.println("Bhagada");
	}

	public static void main(String[] args) {
		System.out.println("-----------MothodOverloading-----------");
		System.out.println("Main Start");
		MothodOverloading m = new MothodOverloading();
		m.dance();
		m.dance(12);
		m.dance('A');
		m.dance("Abhinav");
		m.dance(12, 34.6);
		m.dance(45.23, 56);
		System.out.println("Main end");

	}

}
