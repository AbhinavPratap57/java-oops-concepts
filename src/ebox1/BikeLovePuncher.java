package ebox1;

import java.util.Scanner;

public class BikeLovePuncher {

	public static void main(String[] args) {
		System.out.println("Main Start");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the 1st number = ");
		int a = sc.nextInt();
		System.out.println("Enter the 2st number = ");
		int b = sc.nextInt();
		try {
			System.out.println(a / b);
		}catch( ArithmeticException e1)
		{
		System.out.println("Zero is not divisible..");	
		}
		System.out.println("Hi ....cutie");
		System.out.println("Main End");
	}

}
