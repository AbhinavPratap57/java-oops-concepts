package ebox1;

//Finally keyword
import java.util.Scanner;

public class Finally {

	public static void main(String[] args) {
		System.out.println("---------------20/01/26---------------");
		System.out.println("---------Finally keyword--------------");
		System.out.println("Main Start");
		int[] arr = { 20, 30, 40, 40, 50, 70, 60 };
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter index print value= ");
		int n = sc.nextInt();
		try {
			System.out.println(arr[n]);
		} catch (ArrayIndexOutOfBoundsException a1) {
			System.out.println("Array Index Out Of Bounds Exception is handled");
		} finally {
			sc.close();
			System.out.println("Thank you Visit again..");
		}

	}

}
