package ebox3;
//After overriding toString() method
import java.util.Scanner;

class Toyota extends Object {
	String colour;
	int speed;
	double price;

	public Toyota(String colour, int speed, double price) {
		this.colour = colour;
		this.speed = speed;
		this.price = price;
	}


	@Override
	public String toString() {
		return "Toyota colour is "+colour+" Speed is "+speed+
				" price in cr. is  "+price;
	}

}
public class Nano {
	public static void main(String[] args) {
		System.out.println("---------------22/01/26---------------");
		System.out.println("--------- Object (toString )--------------");
		System.out.println("--------- After overriding toString() method----------");
		System.out.println("Main Start");

		Toyota t1 = new Toyota("Black", 300, 5.5);
		System.out.println(t1);
		System.out.println(t1.toString());
		System.out.println("----------------------------------------");

		Toyota t2 = new Toyota("White", 250, 3.5);
		System.out.println(t2);
		System.out.println(t2.toString());
		System.out.println("Main End");

	}

}
