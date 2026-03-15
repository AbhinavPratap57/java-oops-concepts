package box1;
//same class & same package
public class AccessSpecifier {
	public int a=100;
	protected int b=200;
	int c=300;
	private int d=400;
	
	public void race1() {
		System.out.println("Public Access Specifier Method");
	}
	protected void race2() {
		System.out.println("protected Access Specifier Method");
	}
	 void race3() {
		System.out.println("PKG-level Access Specifier Method");
	}
	private void race4() {
		System.out.println("Private Access Specifier Method");
	}

	public static void main(String[] args) {
		System.out.println("1.same package and different class");
		System.out.println("Main Start");
		AccessSpecifier a1=new AccessSpecifier();
		System.out.println(a1.a);
		System.out.println(a1.b);
		System.out.println(a1.c);
		System.out.println(a1.d);
		a1.race1();
		a1.race2();
		a1.race3();
		a1.race4();
		System.out.println("Main End");

	}

}
