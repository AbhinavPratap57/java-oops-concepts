package ebox1;
//Unchecked Exception(NullPointerException)

public class UncheckedException {
	int i=50;

	public static void main(String[] args) {
	      System.out.println("---------------20/01/26---------------");
		System.out.println("---------------Unchecked Exception-------------");
		System.out.println("Main Start");
		UncheckedException u1 =null;
		u1=new UncheckedException();
		try {
		System.out.println(u1.i);
		}catch(NullPointerException n1) {
			System.out.println("Null Pointer Exception is handled");
		}
		System.out.println("Main End");

	}

}
