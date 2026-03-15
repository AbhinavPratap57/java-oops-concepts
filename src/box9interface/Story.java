package box9interface;
interface Action{
	void fight();
	// we cannot create constructor in interface
		// we can write static method in interface but we cannot override
	static void horror(){
		System.out.println("Scary – creates fear");
	}
	// we cannot override static method but we can override default method
	public default void clear() {
		System.out.println("Easy to understand");
	}
}
class Emotional implements Action{

	@Override
	public void fight() {
		System.out.println("A good story is interesting");
		
	}
	@Override
	public void clear() {
		System.out.println("Complicated story");
	}
	
}
public class Story {

	public static void main(String[] args) {
Emotional e1=new Emotional();
e1.fight();
e1.clear();
System.out.println("---------------");
Action.horror();
	}

}
