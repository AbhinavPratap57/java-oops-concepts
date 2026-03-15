package box9Z;

public class SBIBank implements ATM1, ATM2, ATM3 {

	int totalBal = 0;

	@Override
	public void deposit(int amt1) {
		if (amt1 > 0) {
			totalBal += amt1;
			System.out.println(amt1 + " deposited succesfully");
		} else {
			System.out.println("Invalid Amount.");
		}
	}

	@Override
	public void withdrow(int amt2) {
		if (totalBal >= amt2) {
			totalBal -= amt2;
			System.out.println(amt2 + " withdrow succesfully");
		} else {
			System.out.println("insufficent balance");
		}
	}
	@Override
	public void checkBal() {
		System.out.println("Tatal Avilable Balance ="+ totalBal);

	}

	public static void main(String[] args) {
		System.out.println("-----------ABHINAV PRATAP-----------");
		System.out.println();
		System.out.println("-----------Main Start-----------");
		System.out.println("-----------ATM1-----------");
		ATM1 u1=new SBIBank();
		u1.checkBal();
		u1.deposit(-5000);
		u1.deposit(10000);
		u1.withdrow(4000);
		u1.checkBal();
		System.out.println("-----------ATM2------------");
		ATM2 u2=new SBIBank();
		u2.checkBal();
		u2.deposit(23000);
		u2.deposit(10000);
		u2.withdrow(67000);
		u2.withdrow(7000);
		u2.checkBal();
		System.out.println("-----------ATM3----------");
		ATM3 u3=new SBIBank();
		u3.checkBal();
		u3.deposit(3000);
		u3.withdrow(1500);
		u3.checkBal();
		System.out.println("-----------Main End-----------");
	}

}
