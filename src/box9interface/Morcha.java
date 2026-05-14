package box9interface;

interface Raaz {
	public static final int n=100;
	//private int g=12;
	int m=500;
	public abstract void kill();

	void bhoot();
}

class Neta implements Raaz {

	@Override
	public void kill() {
		System.out.println("Gun se muder");
	}

	@Override
	public void bhoot() {
		System.out.println("Chudel");

	}

}
class A{
	int a=200;
	//void kill();
	//void bhoot();

	
}

public class Morcha {

	public static void main(String[] args) {
		System.out.println("---12/01/26------------Interface-----------");
		System.out.println("Main Start");
		Raaz r1 = new Neta();
		System.out.println(r1.n);
		System.out.println(r1.m);
		r1.kill();
		r1.bhoot();
		System.out.println(new A().a);
		System.out.println("Main End");
	}

}
