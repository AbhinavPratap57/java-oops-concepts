package box3;

class Father {
	void gold() {
		System.out.println("10-kg gold");
	}
	void land() {
		System.out.println("100 hect Land");
	}
}
class Abhinav extends Father {
	void house() {
		System.out.println("340 sq/fit");
	}
}
class Pratap extends Abhinav {
}
public class Inheritance {

	public static void main(String[] args) {
		System.out.println("---------Inheritance-----------");
		System.out.println("Main Start");
		Abhinav a1 = new Abhinav();
		a1.gold();
		a1.land();
		System.out.println("--------------------");
		Pratap p1 = new Pratap();
		p1.gold();
		p1.land();
		p1.house();

		System.out.println("Main End");

	}

}
