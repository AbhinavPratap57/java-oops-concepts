package ebox1;
//throws keyword
public class ThrowsUsed 
{
	public static void jadoo() throws InterruptedException {
		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
			Thread.sleep(600);
		}
	}

	public static void main(String[] args) {
	      System.out.println("---------------20/01/26---------------");
		System.out.println("---------Throws keyword--------------");
		System.out.println("Main Start");
		try {
		jadoo();
		}catch(InterruptedException t2) {
			System.out.println("Interrupted Exception is Handled ");
		}
		System.out.println("Main End");
	}
}
