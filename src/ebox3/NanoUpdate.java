package ebox3;
//Before overriding toString() method
import java.util.Scanner;

class Toyota1 extends Object {
	String colour;
	int speed;
	double price;

	public Toyota1(String colour, int speed, double price) {
		this.colour = colour;
		this.speed = speed;
		this.price = price;
	}

}

public class NanoUpdate {
	public static void main(String[] args) {
		System.out.println("---------------22/01/26---------------");
		System.out.println("--------- Object (toString )--------------");
		System.out.println("--------- Before overriding toString() method--------------");
		System.out.println("Main Start");

		Toyota1 t1 = new Toyota1("Black", 300, 5.5);
		System.out.println(t1);
		System.out.println(t1.toString());
		System.out.println("----------------------------------------");

		Toyota1 t2 = new Toyota1("White", 250, 3.5);
		System.out.println(t2);
		System.out.println(t2.toString());
		System.out.println("Main End");

	}

}
