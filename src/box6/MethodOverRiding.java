package box6;

class Father {
	void house() {
		System.out.println("2 bhk flat building ");
	}
}

class Abhinav extends Father {
	@Override
	void house() {
		System.out.println("4 bhk flat building ");
	}
}

public class MethodOverRiding {

	public static void main(String[] args) {
		System.out.println("-----------MothodOverRiding----------");
		System.out.println("Main Start");
		Father f1 = new Father();
		f1.house();
		System.out.println("------------------");
		Abhinav a1 = new Abhinav();
		a1.house();
		System.out.println("---------another---------");
		Father f2 = new Abhinav();
		f2.house();

		System.out.println("Main End");

	}

}
