package box6;

public class SumMethodOver {
	void sum() {
		System.out.println("Adding the the number which are passing the method");
	}

	void sum(int a, int b) {
		int add = a + b;
		System.out.println("Adding the the number- " + a + "+" + b + "=" + add);
	}

	void sum(int a, int b, int c) {
		int add = a + b + c;
		System.out.println("Adding the the number- " + a + "+" + b + "+" + c + "=" + add);
	}

	void sum(int a, int b, int c, int d) {
		int add = a + b + c + d;
System.out.println("Adding the the number- " + a + "+" + b + "+" + c + "+" + d + "=" + add);
	}

	public static void main(String[] args) {
		System.out.println("-----------Mothodloading-----------");
		System.out.println("Main Start");
		SumMethodOver sm = new SumMethodOver();
		sm.sum();
		sm.sum(12, 34);
		sm.sum(123, 345, 567);
		sm.sum(12, 34, 56, 67);
		System.out.println("Main End");
	}

}