package box9ZZ;

public class ZCalcurator implements User1,User2,User3 {
	int total=0;
	@Override
	public void addition(int a, int b) {
		total=a+b;
		System.out.println("Addition of "+a+" and "+b+" = "+total);
	}
	@Override
	public void subtracttion(int a, int b) {
		total=a-b;
		System.out.println("subtracttion of "+a+" and "+b+" = "+total);		
	}

	@Override
	public void multiplication(int a, int b) {
		total=a*b;
		System.out.println("multiplication of "+a+" and "+b+" = "+total);		
	}

	@Override
	public void devision(int a, int b) {
		total=a/b;
		System.out.println("devision of "+a+" and "+b+" = "+total);		
	}
	public static void main(String[] args) {
		System.out.println("-----------ABHINAV PRATAP-----------");
		System.out.println();
		System.out.println("-----------Main Start-----------");
		System.out.println("-----------User1-----------");
		User1 u1=new ZCalcurator();
		u1.addition(12,23);
		u1.subtracttion(56, 43);
		u1.multiplication(23, 12);
		u1.devision(56, 23);
		System.out.println("-----------User2-----------");
		User1 u2=new ZCalcurator();
		u2.addition(120,230);
		u2.subtracttion(560, 430);
		u2.multiplication(203, 102);
		u2.devision(560, 203);
		System.out.println("-----------User3-----------");
		User1 u3=new ZCalcurator();
		u3.addition(120,23);
		u3.subtracttion(560, 43);
		u3.multiplication(230, 12);
		u3.devision(560, 23);
		System.out.println("-----------Main Start-----------");
	}

}
