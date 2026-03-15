package box9ZZ;

public class Company implements Emp1, Emp2, Emp3 {

	@Override
	public void empid(int a) {
		System.out.println("Employee id = " + a);
	}

	@Override
	public void sal(int b) {
		System.out.println("Employee salary = " + b);
	}

	@Override
	public void design(String s) {
		System.out.println("Employee designation = " + s);

	}

	public static void main(String[] args) {
		System.out.println("--------Emp1------------");
		Emp1 e1 = new Company();
		e1.empid(101);
		e1.sal(120000);
		e1.design("Manager");
		System.out.println("--------Emp2------------");
		Emp2 e2 = new Company();
		e2.empid(102);
		e2.sal(40000);
		e2.design("TeamLeader");
		System.out.println("--------Emp3------------");
		Emp3 e3 = new Company();
		e3.empid(103);
		e3.sal(20000);
		e3.design("Employee");
		System.out.println("--------------------");
	}

}
