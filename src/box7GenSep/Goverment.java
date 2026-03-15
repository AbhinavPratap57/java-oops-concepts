package box7GenSep;

public class Goverment {

	// Generalization
	void aadharCard(Person p) {
		System.out.println(p.name + " will having aadhar Card.");
	}

	// Specialization
	void scholarShip(Student s) {
		if (s.per >= 85) {
			System.out.println(s.name + " will getting scholarShip from college.");
		} else {
			System.out.println(s.name + " podai karo aour time pass mat karo.");
		}
	}

	void taxPayment(Employee e) {
		if (e.sal * 12 >= 1000000) {
			System.out.println(e.name + " Paying tax for Govt.");
		} else {
			System.out.println(e.name + " no need to pay.");
		}
	}

}
