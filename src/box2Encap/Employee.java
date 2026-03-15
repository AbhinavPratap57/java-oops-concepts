package box2Encap;

public class Employee {
	private String name;
	final private int empid;
	private double sal;

	public Employee(String name, int empid, double sal) {

		this.name = name;
		this.empid = empid;
		this.sal = sal;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSal() {
		return sal;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}

	public int getEmpid() {
		return empid;
	}

	public static void main(String[] args) {

	}

}
