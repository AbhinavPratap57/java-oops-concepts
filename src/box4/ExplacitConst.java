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
		System.out.println("-----------Tappu----------");
		Tappu t1 = new Tappu("Abhinav");
		System.out.println("-----------Jethalal----------");
		Jethalal j1=new Jethalal(12,34);
		System.out.println("-----------Champaklal----------");
		Champaklal c1=new Champaklal('A');
		System.out.println("Main End");
		
	}
}
