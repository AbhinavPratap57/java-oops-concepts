package oops1;

class Login {
	String email;
	long phoneNo;
	int pass;

	public Login(String email, int pass) {
		System.out.println("Constructor 1");
		this.email = email;
		this.pass = pass;
	}

	public Login(long phoneNo, int pass) {
		System.out.println("Constructor 2");
		this.phoneNo = phoneNo;
		this.pass = pass;
	}

}

public class Gmail {

	public static void main(String[] args) {

		System.out.println("<-------------Constructor overloading-------------->");
		System.out.println("Main Start");
		System.out.println("--------------------------------------");
		Login l1 = new Login("pratap123@gmail.com", 12345);
		System.out.println("--------------------------------------");

		Login l2 = new Login(235253456, 12345);
		System.out.println("--------------------------------------");
		System.out.println("Main End ");
	}

}
