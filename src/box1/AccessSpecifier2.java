package box1;
// same package and different class

public class AccessSpecifier2 {

	public static void main(String[] args) {
		System.out.println("2.same package and different class");
		System.out.println("Main Start");

		AccessSpecifier a1 = new AccessSpecifier();
		System.out.println(a1.a);
		System.out.println(a1.b);
		System.out.println(a1.c);
		//System.out.println(a1.d); // because private
		a1.race1();
		a1.race2();
		a1.race3();
		//a1.race4();               // because private
		System.out.println("Main End");

	}

}
