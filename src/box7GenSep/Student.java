package box7GenSep;

public class Student extends Person {
	int rollNo;
	double per;
	String college;

	public Student(String name, int age, char gen, int rollNo, double per, String college) {
		super(name, age, gen);
		this.rollNo = rollNo;
		this.per = per;
		this.college = college;
	}

	@Override
	void info() {
		System.out.println("Student name is " + name + " Age is " + age + " Gender is " + gen + " RollNO is " + rollNo
				+ " Percentage is " + per + " College name is " + college);

	}
}
