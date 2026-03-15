package box3;

class champaklal {
	void land() {
		System.out.println("200 Acres land ");
	}

	void house() {
		System.out.println("gokuldham house 1 ");
	}

}

class Jethalal extends champaklal {
	void shop() {
		System.out.println("Gada Electronic ");
	}
}

class Tappu extends Jethalal {
	void car() {
		System.out.println("Farari Car");
	}
}
public class Multilevelinheritance {

	public static void main(String[] args) {
		System.out.println("------------Multilevelinheritance-------------");
		System.out.println("Main Start");
		Jethalal j1 = new Jethalal();
		j1.land();
		j1.house();
		j1.shop();
		// j1.car(); CTE
		System.out.println("---------------------------");
		Tappu t1 = new Tappu();
		t1.land();
		t1.house();
		t1.shop();
		t1.car();
		System.out.println("Main End");
	}
}
