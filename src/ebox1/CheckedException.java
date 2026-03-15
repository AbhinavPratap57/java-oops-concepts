package ebox1;
//Checked Exception (InterruptedException)
public class CheckedException {

	public static void main(String[] args) {
	      System.out.println("---------------20/01/26---------------");
		System.out.println("------------Checked Exception-----------");
		System.out.println("Main Start");
		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				System.out.println("Interrupted Exception");
			}
		}
		System.out.println("Main End");

	}

}
