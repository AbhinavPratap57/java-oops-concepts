package practiceOOPs;

class Employee
 {
	final String empId;
	String ename;
	double salary;

	private static int randomNum =701;

	Employee(String ename, double salary) {
		this.empId = "2024TCS"+randomNum++;
		this.ename = ename;
		this.salary = salary;
	}
  void info() {
	System.out.println("Emp id="+empId+"name="+ename+" salary"+salary); 
 }
 }
 public class UniqueId{
public static void main(String[] args) {
	Employee u1=new Employee("abhi",70000);
	u1.info();
	Employee u2=new Employee("abhi",70000);
	u2.info();
}
 }

