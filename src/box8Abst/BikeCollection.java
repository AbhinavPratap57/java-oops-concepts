package box8Abst;

abstract class Bike {          //abstract class
	abstract void royalEnfield();  //abstract method

	abstract void bajajPulsar();

	abstract void heroSplendor();

	void hondaShine() {        //concrete method
		System.out.println("4.Smooth engine with excellent fuel efficiency for daily use. ");
	}
}
abstract class PopularBike extends Bike {
	@Override
	void royalEnfield() {
		System.out.println("1.Famous for its timeless design and strong road presence.");
	}
	@Override
	void bajajPulsar() {
		System.out.println("2.Known for sporty performance at an affordable price.");
	}
}
class Abhinav3 extends PopularBike { //concrete class
	@Override
	void heroSplendor() {
		System.out.println("3.India’s most trusted bike for mileage and reliability.");
	}
}
public class BikeCollection {
	public static void main(String[] args) {
		System.out.println("---------Abstraction--------------");
		System.out.println("---------Abbhinav Pratap--------------");
		System.out.println("Main Start");
		Abhinav3 a = new Abhinav3();
		a.royalEnfield();
		a.bajajPulsar();
		a.heroSplendor();
		a.hondaShine();
		System.out.println("Main End");
	}

}
