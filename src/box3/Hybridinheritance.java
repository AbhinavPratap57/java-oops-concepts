package box3;

class GrandFather {
	void house() {
		System.out.println("GrandFather house ");
	}

	void land() {
		System.out.println("GrandFather Land ");
	}

}

class Father2 extends GrandFather {
	void newland() {
		System.out.println("Father new Land ");
	}

	void insurance() {
		System.out.println("Father Health insurance ");

	}
}

class Ashish1 extends Father2 {
	void job() {
		System.out.println("Coal India Job ");
	}

}

class Khushboo extends Father2 {
	void car() {
		System.out.println("RollsRoylce");
	}
}

class Uncle extends GrandFather {
	void newhouse() {
		System.out.println("Bhadohi house");
	}

}

class nityansh extends Uncle {
	void admition() {
		System.out.println("CBSC school");
	}
}

class Chiku extends Uncle {
	void cycle() {
		System.out.println("New cycle");
	}
}

public class Hybridinheritance {

	public static void main(String[] args) {
		System.out.println("------------Hybridinheritance-------------");
		System.out.println("Main Start");
		System.out.println("------Father Call-----------");
		Father2 f2 = new Father2();
		f2.house();
		f2.land();
		f2.newland();
		f2.insurance();
		System.out.println("------Ashish Call-----------");
		Ashish1 a2 = new Ashish1();
		a2.house();
		a2.land();
		a2.newland();
		a2.insurance();
		a2.job();
		System.out.println("------Khushboo Call-----------");
		Khushboo k = new Khushboo();
		k.house();
		k.land();
		k.newland();
		k.insurance();
		k.car();
		System.out.println("---------------------------");
		System.out.println("------Uncle Call-----------");
		Uncle u = new Uncle();
		u.house();
		u.land();
		u.newhouse();
		System.out.println("------Nityansh Call-----------");
		nityansh n = new nityansh();
		n.house();
		n.land();
		n.newhouse();
		n.admition();
		System.out.println("------Chiku Call-----------");
		Chiku c = new Chiku();
		c.house();
		c.land();
		c.newhouse();
		c.cycle();
		System.out.println("---------------------------");
		System.out.println("Main End");

	}

}
