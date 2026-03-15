package box9interface;

interface Everest {
	void strong();

	void tall();
}

interface Himalayas {
	void strong();

	void tall();
}

interface NandaDevi {
	void strong();

	void tall();
}

class FamousMountain {
	void solid() {
		System.out.println("Mountain that is strong,stable. ");
	}

	void highter() {
		System.out.println("Mountain that is highter than other. ");
	}
}

class NoramalMountain extends FamousMountain implements Everest, Himalayas, NandaDevi {
	@Override
	public void strong() {
		System.out.println("Mountain that is strong, stable, and made of hard rock.");
	}

	@Override
	public void tall() {
		System.out.println("Mountain that Tall describes something has great height.");
	}
}

public class MountainView {
	public static void main(String[] args) {
		System.out.println("--------------Multiple inheritance-----------");
		System.out.println("------------Everest----------");
		Everest e1 = new NoramalMountain();
		e1.strong();
		e1.tall();
		System.out.println("------------Himalayas----------");
		Himalayas h1 = new NoramalMountain();
		h1.strong();
		h1.tall();
		System.out.println("------------NandaDevi----------");
		NandaDevi n1 = new NoramalMountain();
		n1.strong();
		n1.tall();
		System.out.println("------------NoramalMountain----------");
		NoramalMountain nm1 = new NoramalMountain();
		nm1.solid();
		nm1.highter();
		nm1.strong();
		nm1.tall();
	}

}
