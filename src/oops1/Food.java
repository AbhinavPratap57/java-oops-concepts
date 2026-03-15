package oops1;

class Rice {
	String name;
	int quantity;
	double preKg;
	int price;

	Rice() {
		System.out.println(" Type of Rice....");
}
	Rice(String name) {
		System.out.println(" Name of Rice.... ");
	}
	Rice(String name, int quantity) {
		System.out.println(" Name of Rice  &  quantity ");
	}
	Rice(String name, int quantity, double preKg) {
		System.out.println(" Name of Rice  &  quantity & per KG  ");
	}
	Rice(String name, int quantity, double preKg, int price) {
		System.out.println(" Name of Rice  &  quantity & per KG &  price ");
	}
}
public class Food {
	public static void main(String[] args) {	
	System.out.println("<-------------Constructor overloading-------------->");
		System.out.println("Main Start");
		System.out.println("--------------------------------------");
		Rice r1 = new Rice();
		System.out.println(r1);
		System.out.println("--------------------------------------");
		Rice r2 = new Rice("Basmati");
		System.out.println("--------------------------------------");
		Rice r3 = new Rice("Basmati", 50);
		System.out.println("--------------------------------------");
		Rice r4 = new Rice("Basmati", 50, 41.5);
		System.out.println("--------------------------------------");
		Rice r5 = new Rice("Basmati", 50, 41.5, 1500);
		System.out.println("--------------------------------------");
		System.out.println("Main End ");
	}

}
