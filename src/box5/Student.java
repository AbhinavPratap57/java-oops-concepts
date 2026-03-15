package box5;

public class Student extends Person {

	int rollno;
	double percentage;
	String collegeName;

	public Student(String name, int age, char gen, int rollno,
			double percentage, String collegeName) {
		super(name, age, gen);
		this.rollno = rollno;
		this.percentage = percentage;
		this.collegeName = collegeName;
		
	System.out.println("Inside Student Constractor");
	}

}
