package box9interface;

interface Hari {
	void love();
	void party();
}
interface Akash {
	void love();
	void party();
}
interface Sumit {
	void love();
	void party();
}
class Prashil {
	void house() {
		{
			System.out.println("Big house");
		}
	}
	void gold() {
		{
			System.out.println("10 kg gold");
		}
	}
}
class Maya extends Prashil implements Hari, Akash, Sumit {
	@Override
	public void love() {
		System.out.println("Maya Controliing love ");
	}

	@Override
	public void party() {
		System.out.println("Maya Controliing parties ");

	}

}

public class BrithdayParty {
	public static void main(String[] args) {
		System.out.println("--------Hari---------");
		Hari h1 = new Maya();
		h1.love();
		h1.party();
		System.out.println("---------Akash--------");
		Akash a1 = new Maya();
		a1.love();
		a1.party();
		System.out.println("---------Sumit--------");
		Sumit s1 = new Maya();
		s1.love();
		s1.party();
		System.out.println("--------Maya---------");
		Maya m1 = new Maya();
		m1.love();
		m1.party();
		m1.house();
		m1.gold();
	}
}
