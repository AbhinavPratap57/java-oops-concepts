package box7GenSep;

public class Election {

	public static void main(String[] args) {
		System.out.println("---Generalization Method and Specialization Method----");
		System.out.println("Main Start");
		Goverment g1 = new Goverment();
		Person p1 = new Person("Ashish", 24, 'M');
		Student s1 = new Student("Abhinav", 26, 'M', 57, 89, "SBS College");
		Employee e1 = new Employee("Santosh", 21, 'M', 201, 70000, "Senior Manager");
		System.out.println("--------------- Generalization Method-----------------");
		g1.aadharCard(p1);
		g1.aadharCard(s1);
		g1.aadharCard(e1);
		System.out.println("------------------------------------------------------");
		System.out.println("-----------------Specialization Method----------------");
		//g1.scholarShip(p1);  //CTE
		g1.scholarShip(s1);
		//g1.scholarShip(e1);  //CTE
		System.out.println("------------------------------------------------------");
		//g1.taxPayment(p1);  //CTE
		//g1.taxPayment(s1);  //CTE
		g1.taxPayment(e1);
		System.out.println("Main End");

	}

}
