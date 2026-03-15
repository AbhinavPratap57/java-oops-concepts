package box9interface;

interface Kind {
	void honest();

	// we cannot create constructor in interface
	// we can write static method in interface but we cannot override
	static void knowledgeable() {
		System.out.println("Knowledgeable person");
	}

	// we cannot override static method but we can override default method
	public default void Supportive() {
		System.out.println("Understand and Supportive");
	}
}
class Responsible implements Kind {

	@Override
	public void honest() {
		System.out.println("A good teacher is honest");
	}
	@Override
	public void Supportive() {
		System.out.println("Support every situation");
	}
}
public class Teacher {

	public static void main(String[] args) {
		Responsible r1 = new Responsible();
		System.out.println("-------Abhinav Pratap------------");
		r1.honest();
		r1.Supportive();
		System.out.println("---------------");
		Kind.knowledgeable();
	}

}
