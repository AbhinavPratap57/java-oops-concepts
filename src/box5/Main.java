package box5;

public class Main {
public static void main(String[] args) {
	System.out.println("---------Explicit Const--------------");
	System.out.println("Main Start");
	Student s1=new Student("Abhinav",26,'M',57,82.16,"SBSB inter college");
	System.out.println(s1.name);
	System.out.println(s1.age);
	System.out.println(s1.gen);
	System.out.println(s1.rollno);
	System.out.println(s1.percentage);
	System.out.println(s1.collegeName);
	System.out.println("-------------------------------------");
	Employee e1=new Employee("Ashish", 24,'M', 355, 90000, "MT");
	System.out.println(e1.name);
	System.out.println(e1.age);
	System.out.println(e1.gen);
	System.out.println(e1.empid);
	System.out.println(e1.sal);
	System.out.println(e1.degisnation);
	System.out.println("Main End");

	
}
}
