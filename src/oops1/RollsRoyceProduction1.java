package oops1;

class RollsRoyce1 {
	String colour;
	int price;
	double speed;

	public RollsRoyce1(String colour, int price, double speed) {
		this.colour = colour;
		this.price = price;
		this.speed = speed;
	}

	void info() {
		System.out.println("Colour is = " + colour + "  " + ",price is = " + price + "cr , speed is = " + speed);
	}
}

public class RollsRoyceProduction1 {

	public static void main(String[] args) {
		RollsRoyce1 r1 = new RollsRoyce1("Green", 15, 350);
		r1.info();
	}

}
