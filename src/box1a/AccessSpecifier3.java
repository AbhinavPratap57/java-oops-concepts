package box1a;

//3.diff package and diff class
import box1.AccessSpecifier;

public class AccessSpecifier3 {

	public static void main(String[] args) {
		System.out.println("3.diff package and diff class");
		System.out.println("Main Start");

		AccessSpecifier a1 = new AccessSpecifier();
		System.out.println(a1.a);
		// System.out.println(a1.b);
		// System.out.println(a1.c);
		// System.out.println(a1.d);
		a1.race1();
		// a1.race2(); //protected
		// a1.race3(); // pkg-level
		// a1.race4(); // private
		System.out.println("Main End");

	}
}
