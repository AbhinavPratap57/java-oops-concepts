package box8Abst;

abstract class Fruit {          //abstract class
		abstract void apple();  //abstract method

		abstract void mango();

		abstract void orange();

		void banana() {        //concrete method
			System.out.println("4.Banana for energy ");
		}
	}
	abstract class SpecificFruit extends Fruit {

		@Override
		void apple() {
			System.out.println("1.Apple making skin better");
		}
		@Override
		void mango() {
			System.out.println("2.Mango sweet and taste");
		}
	}
	class AbhinavP extends SpecificFruit { //concrete class
		@Override
		void orange() {
			System.out.println("3.Orange yellow color");
		}
	}
	public class FruitCollection {
		public static void main(String[] args) {
			System.out.println("---------Abstraction--------------");
			System.out.println("Main Start");
			AbhinavP a = new AbhinavP();
			a.apple();
			a.mango();
			a.orange();
			a.banana();
			System.out.println("Main End");
			}
	}
