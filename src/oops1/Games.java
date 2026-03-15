package oops1;

class Pubg {
	String gun;
	int rank;
	double kr;
	public Pubg(String gun, int rank, double kr) {
		this.gun = gun;
		this.rank = rank;
		this.kr = kr;
		System.out.println("This  is = "+this);
	}
	void info() {
		System.out.println("Name of Gun = " + gun + ", Rank in the game = " + rank		
				+ " , Killing ratio = " + kr);
	}
}
public class Games {
	public static void main(String[] args) {
		System.out.println("----------'This' Keyword Home Work 2----------------");

		System.out.println("Main Start");
		System.out.println("------------------------Object 1--------------------------");

		Pubg p1 = new Pubg("m416", 35, 3.6);
		p1.info();
		System.out.println("P1 contain = "+p1);

		System.out.println("------------------------Object 2--------------------------");

		Pubg p2 = new Pubg("AKM", 13, 5.8);
		p2.info();
		System.out.println("P2 contain = "+p2);

		System.out.println("------------------------Object 3--------------------------");

		Pubg p3 = new Pubg("UMP", 45, 4.9);
		p3.info();
		System.out.println("P3 contain = "+p3);

		System.out.println("Main End");
	}
}
