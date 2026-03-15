package box8Abst;
abstract class Animal {          //abstract class
		abstract void dog();  //abstract method

		abstract void cat();

		abstract void cow();

		void goat() {        //concrete method
			System.out.println("4.Provides milk and meat ");
		}
	}
	abstract class SpecificAnimal extends Animal {

		@Override
		void dog() {
			System.out.println("1.Loyal and protective");
		}
		@Override
		void cat() {
			System.out.println("2.Independent and alert");
		}
	}
	class Abhinav2 extends SpecificAnimal { //concrete class
		@Override
		void cow() {
			System.out.println("3.Provides milk and dairy products");
		}
	}
	public class AnimalCollection {
		public static void main(String[] args) {
			System.out.println("---------Abstraction--------------");
			System.out.println("---------Abbhinav Pratap--------------");
			System.out.println("Main Start");
			Abhinav2 a = new Abhinav2();
			a.dog();
			a.cat();
			a.cow();
			a.goat();
			System.out.println("Main End");
			}
	}
