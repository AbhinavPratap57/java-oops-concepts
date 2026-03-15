package box2Encap;



public class Principle {

	public static void main(String[] args) {
		Student s1=new Student("Abhinav",201,82);
		Student s2=new Student("Shubham",202,85);
		System.out.println(s1.getName());
		System.out.println(s1.getStuid());
		System.out.println(s1.getParcentage());
		System.out.println(s2.getName());
		System.out.println(s2.getStuid());
		System.out.println(s2.getParcentage());
		s1.setName("Abhinav Pratap");
		System.out.println(s1.getName());
		s2.setName("Shubham Sharma");
		System.out.println(s2.getName());

	}

}
