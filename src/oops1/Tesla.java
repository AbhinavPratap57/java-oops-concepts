package oops1;
class CyberCab{
	String colour;
	int speed;
	double bCap;
	public CyberCab(String colour, int speed, double bCap) {
	
		this.colour = colour;
		this.speed = speed;
		this.bCap = bCap;
		System.out.println("This is = "+this);
	}
	void details() {
		System.out.println("Colour = "+colour+" ,Speed = "+speed+" ,Battery Capicity = "+bCap);
	}
}
public class Tesla {

	public static void main(String[] args) {
		System.out.println("----------'This' Keyword class----------------");

		System.out.println(" Main Start");
		CyberCab c1=new CyberCab("Blue",150,5.5);
		c1.details();
		System.out.println("----------------------");
		CyberCab c2=new CyberCab("Red",180,9.5);
		c2.details();
		System.out.println("----------------------");
		CyberCab c3=new CyberCab("Green",190,11.5);
		c3.details();
		System.out.println(" Main End");

	}

}
