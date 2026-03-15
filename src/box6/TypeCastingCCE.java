package box6;

class Dad {
	int i = 100;
}

class Son extends Dad {
	int x = 200;
}

class Doughter extends Dad {
	int y = 600;
}

public class TypeCastingCCE {

	public static void main(String[] args) {
		System.out.println("Main Start");
		Dad d1 = new Son(); //UpCasting
		d1 = (Doughter) d1; //DownCasting //CCE
		Doughter e1 = (Doughter) d1;
	}

}
