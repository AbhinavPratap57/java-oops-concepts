package box5;

public class Employee extends Person {
	int empid;
	double sal;
	String degisnation;

	public Employee(String name, int age, char gen, int empid,
			double sal, String degisnation) {
		super(name, age, gen);
		this.empid = empid;
		this.sal = sal;
		this.degisnation = degisnation;
		System.out.println("Inside Employee Constractor");

	}

}
