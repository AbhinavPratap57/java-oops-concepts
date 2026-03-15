package box9ZZ;

class Battery {
	int x = 57;

	void capacity() {
		System.out.println("5000 MAH battary");
	}
}

class Mobile {
	static Battery b1 = new Battery();
	int i = 31;

	void game() {
		System.out.println("Paying Games....BGMI");
	}
}

public class ZUser {

	public static void main(String[] args) {
		System.out.println("-------------Has A realtionship---------------");
		System.out.println("Main start");
		Mobile m1 = new Mobile();
		System.out.println(m1.i);
		m1.game();
		
		System.out.println("----------Battery-----------");
		System.out.println(m1.b1.x);
		System.out.println(Mobile.b1.x);
		m1.b1.capacity();
		System.out.println("Main End");	
	}
}
