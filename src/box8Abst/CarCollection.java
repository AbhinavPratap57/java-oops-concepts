package box8Abst;

abstract class Car {          //abstract class
	abstract void swift();  //abstract method

	abstract void toyoto();

	abstract void honda();

	void mahindra() {        //concrete method
		System.out.println("4.Mahindra scorpio ");
	}
}
abstract class PopularCar extends Car {

	@Override
	void swift() {
		System.out.println("1.Maruti Suzuki");
	}
	@Override
	void toyoto() {
		System.out.println("2.Toyoto innova");
	}
}
class Abhinav extends PopularCar { //concrete class
	@Override
	void honda() {
		System.out.println("3.Honda city");
	}
}
public class CarCollection {
	public static void main(String[] args) {
		System.out.println("---------Abstraction--------------");
		System.out.println("---------Abbhinav--------------");

		System.out.println("Main Start");
		Abhinav v = new Abhinav();
		v.swift();
		v.toyoto();
		v.honda();
		v.mahindra();
		System.out.println("Main End");
	}

}
