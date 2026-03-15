package ebox2;

import java.util.Scanner;

// custom checked Exception
class MandBudhiException extends Exception {
	// nothing
}

public class HDFCBank {

	public static void withdrow(int amt) throws MandBudhiException {
		int bal = 20000;
		if (amt <= bal) {
			System.out.println("Withdrow successfull.");
		} else {

			throw new MandBudhiException();
		}
	}

	public static void main(String[] args) {
		System.out.println("---------------21/01/26---------------");
		System.out.println("--------- Custom user defined Exception--------------");
		System.out.println("Main Start");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the amount you want like to withdrow  ");
		int amt = sc.nextInt();
		try {
			withdrow(amt);
		} catch (MandBudhiException m1) {
			System.out.println("Baap ko bol balance karane ko...");
		} finally {
			System.out.println("Thank you visit again...");
		}
		System.out.println("Main End ");

	}

}
