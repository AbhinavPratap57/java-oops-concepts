package box9interface;

interface Ganga {
	void pure();

	void clean();
}

interface Yamuna {
	void pure();

	void clean();
}

interface Godavari {
	void pure();

	void clean();
}

class FamousRiver {
	void longest() {
		System.out.println("Longest river in India ");
	}

	void useful() {
		System.out.println("The river is clean and deep. ");
	}
}

class NoramalRiver extends FamousRiver implements Ganga, Godavari, Yamuna {
	@Override
	public void pure() {
		System.out.println("Natural and unspoiled");
	}

	@Override
	public void clean() {
		System.out.println("Safe and fresh");
	}
}

public class MultipleInheritance {
	public static void main(String[] args) {
		System.out.println("--------------Multiple inheritance-----------");
		System.out.println("------------Ganga----------");
		Ganga g1 = new NoramalRiver();
		g1.pure();
		g1.clean();
		System.out.println("------------Yamuna----------");
		Yamuna y1 = new NoramalRiver();
		y1.pure();
		y1.clean();
		System.out.println("------------Godavari----------");
		Godavari g2 = new NoramalRiver();
		g2.pure();
		g2.clean();
		System.out.println("------------NoramalRiver----------");
		NoramalRiver nr1 = new NoramalRiver();
		nr1.pure();
		nr1.clean();
		nr1.longest();
		nr1.useful();
	}

}
