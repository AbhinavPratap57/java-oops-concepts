package oops1;

class Pepsi {
	int energy;
	double carbohydrate;
	double sugar;
	int ml;

	public Pepsi(int energy, double carbohydrate, double sugar, int ml) {

		this.energy = energy;
		this.carbohydrate = carbohydrate;
		this.sugar = sugar;
		this.ml = ml;
		System.out.println("This  is = " + this);
	}

	void measurement() {
		System.out.println("Hom many Energy to gain = " + energy + " , Hom many carbohydrate to gain = " + carbohydrate
				+ " , Hom many sugar to gain = " + sugar + ", Hom many ML = " + ml);
	}

}

public class CoolDrink {
	public static void main(String[] args) {
		
		System.out.println("----------'This' Keyword Home Work 1----------------");

		System.out.println("Main Start");
		System.out.println("----------Object1----------------");
		Pepsi p1 = new Pepsi(150, 41, 31, 355);
		p1.measurement();
		System.out.println("P1 contain = " + p1);
		System.out.println("----------Object2----------------");
		Pepsi p2 = new Pepsi(250, 61, 21, 1000);
		p2.measurement();
		System.out.println("P2 contain = " + p2);
		System.out.println("Main End");

	}
}
