package oops1;
class RollsRoyce{
	 String  colour;
	 int  price;
	 double speed;
	 RollsRoyce(String  c,int  p,double s){
		 System.out.println("Constr start");
		colour=c;
		price=p;
		speed=s;
		 System.out.println("Constr end");

	 }
	 void info() {
		System.out.println("Colour is = "+colour+"  "
				+ ",price is = "+price+"cr , speed is = "+speed); 
	 }
}
public class RollsRoyceProduction {

	public static void main(String[] args) {
		RollsRoyce r1=new RollsRoyce("Blue",12,250);
		r1.info();
		System.out.println("----------------------");
		RollsRoyce r2=new RollsRoyce("yellow",15,350);
		r2.info();
	}

}
