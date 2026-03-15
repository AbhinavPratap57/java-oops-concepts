package box3;
class Father1{
	void ghar() {
		System.out.println("Big House");
	}
	void money() {
		System.out.println("A lot of money ");
	}
	}
class Abhinav1 extends Father1{
	void house(){
		System.out.println("Small house");
	}
}
public class SingleInheritance {

	public static void main(String[] args) {
		System.out.println("----------SingleInheritance----------");
		System.out.println("Main Start");
		Abhinav1 a1=new Abhinav1();
		a1.ghar();
		a1.money();
		a1.house();
		System.out.println("Main End");

	}

}
