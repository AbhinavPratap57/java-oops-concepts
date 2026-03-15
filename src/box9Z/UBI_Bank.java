package box9Z;

public class UBI_Bank implements UBI_ATM1, UBI_ATM2, UBI_ATM3 {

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
		System.out.println("Tatal Avilable Balance =" + totalBal);

	}
	public static void main(String[] args) {
		System.out.println("-----------ABHINAV PRATAP-----------");
		System.out.println();
		System.out.println("-----------Main Start-----------");
		System.out.println("-----------UBI_ATM1-----------");
		UBI_ATM1 u1 = new UBI_Bank();
		u1.checkBal();
		u1.deposit(-6000);
		u1.deposit(60000);
		u1.withdrow(40000);
		u1.checkBal();
		System.out.println("-----------UBI_ATM2------------");
		UBI_ATM2 u2 = new UBI_Bank();
		u2.checkBal();
		u2.deposit(3000);
		u2.deposit(1300);
		u2.withdrow(7000);
		u2.withdrow(2000);
		u2.checkBal();
		System.out.println("-----------UBI_ATM3----------");
		UBI_ATM3 u3 = new UBI_Bank();
		u3.checkBal();
		u3.deposit(6000);
		u3.withdrow(5500);
		u3.checkBal();
		System.out.println("-----------Main End-----------");
	}

}
