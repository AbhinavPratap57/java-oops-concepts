package box1;
//unique employee id generation code----final
class Employee {
	String name;
	String empid;
	double sal;
	private static int randomnum = 201;

	public Employee(String name, double sal) {

		this.name = name;
		this.empid = "2025TCS" + randomnum++;
		this.sal = sal;
	}

	void info() {
		System.out.println("Employee name is " + name + " Empid : " + empid + " Salary :" + sal);
	}
}
public class TCS {
	public static void main(String[] args) {
System.out.println("Main start");
		Employee e1 = new Employee("Abhinav", 100000);
		Employee e2 = new Employee("Ramesh ", 40000);
		Employee e3 = new Employee("Sudhir ", 90000);
		Employee e4 = new Employee("Amit   ", 850000);
		e1.info();
		e2.info();
		e3.info();
		e4.info();
		System.out.println("Main End ");

	}
}