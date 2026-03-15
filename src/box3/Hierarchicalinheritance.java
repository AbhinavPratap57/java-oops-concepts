package box3;

class Pitaji {
	void house() {
		System.out.println("Airoli house 1 ");
	}

	void insurance() {
		System.out.println("Health insurance ");

	}
}

class Abhi extends Pitaji {
	void bike() {
		System.out.println("Splender 125cc");
	}
}
class Ashish extends Pitaji {
	void car() {
		System.out.println("BMW");
	}
}
public class Hierarchicalinheritance {
	public static void main(String[] args) {
		System.out.println("------------Hierarchicalinheritance-------------");
		System.out.println("Main Start");
		Abhi a1 = new Abhi();
		a1.house();
		a1.insurance();
		a1.bike();
		System.out.println("--------------------------");
		Ashish a2 = new Ashish();
		a2.house();
		a2.insurance();
		a2.car();
		System.out.println("Main End");
	}
}
