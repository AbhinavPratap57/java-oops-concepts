package box9interface;

interface Laila {
	void jump();

	// we cannot create constructor in interface
	// we can write static method in interface but we cannot override
	static void dance() {
		System.out.println("HOth rasile..");
	}

	// we cannot override static method but we can override default method
	public default void sing() {
		System.out.println("Laila me laila..");
	}
}

class Uday implements Laila {

	@Override
	public void jump() {
		System.out.println("Jumping .....");

	}

	@Override
	public void sing() {
		System.out.println("baby doll..");

	}

}

public class MumjnuBhai {

	public static void main(String[] args) {
		System.out.println("----------uday--------");
		Uday u1 = new Uday();  //object
		u1.sing();
		u1.jump();
		System.out.println("----------Laila--------");
		Laila.dance();
	}

}
