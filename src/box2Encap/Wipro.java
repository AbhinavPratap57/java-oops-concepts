package box2Encap;

public class Wipro {

	public static void main(String[] args) {
		Employee e1=new Employee("Abhinav",201,90000);
		System.out.println(e1.getName());
		System.out.println(e1.getEmpid());
		System.out.println(e1.getSal());
		e1.setName("Abhinav Pratap");
		System.out.println(e1.getName());
		e1.setSal(234000);
		//System.out.println(e1.getEmpid());
		System.out.println(e1.getSal());

		}

}
