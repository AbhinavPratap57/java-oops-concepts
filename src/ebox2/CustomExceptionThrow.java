package ebox2;

import java.util.Scanner;

public class CustomExceptionThrow {

	public static void main(String[] args) {
		System.out.println("---------------21/01/26---------------");
		System.out.println("--------- Custom user defined Exception--------------");
		System.out.println("Main Start");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the age ");
		int age=sc.nextInt();
		if(age>21) {
			System.out.println("sadi ke age h  - "+age);
		}
		else {
			try {
			throw new SabarKarException();
			}
			catch(SabarKarException s1) {
				System.out.println("Sabar Kar abhi time hai ");
			}
		}
		System.out.println("Main End");

		}

}
