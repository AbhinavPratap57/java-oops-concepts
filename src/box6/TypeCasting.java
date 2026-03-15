package box6;

class Papa{
	int a=100;
	void work() {
		System.out.println("Hard Working .....");
	}
}
class Beta extends Papa{
	int x=12;
	void study() {
		System.out.println("studying .....");
	}
}

public class TypeCasting {

	public static void main(String[] args) {

	 System.out.println("--UpCasting and DownCasting-- ");
		Papa p1=new Beta(); //UpCasting
		System.out.println(p1.a);
		p1.work();
		//System.out.println(p1.x); //CTE
		//p1.study(); //CTE
		System.out.println("---------------------");
		Beta b1=(Beta)p1;     //DownCasting 
		System.out.println(b1.a);
		b1.work();
		System.out.println(b1.x); 
		b1.study(); 
		
	}

}
