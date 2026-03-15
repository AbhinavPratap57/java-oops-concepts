package box4;

class Champaklal {

	Champaklal(char ch) {
		super();
		System.out.println(ch + " Insisde the Champaklal Constractor");
	}
}

class Jethalal extends Champaklal {
	Jethalal(int a, int b) {
		super('P');
		System.out.println(a + " " + b + " Insisde the Champaklal Constractor");
	}
}

class Tappu extends Jethalal {
	Tappu(String s) {
		super(121, 57);
		System.out.println(s + " Insisde the Champaklal Constractor");
	}
}

public class ExplacitConst {

	public static void main(String[] args) {
		System.out.println("-----------Explicit Constractor------------");
		System.out.println("Main start");

		Tappu t1 = new Tappu("Abhinav");
		System.out.println("Main End");
	}
}
