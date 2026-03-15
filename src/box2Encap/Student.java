package box2Encap;

public class Student {
	private String name;
	final private int stuid;
	private double parcentage;

	public Student(String name, int stdid, double parcentage) {
		this.name = name;
		this.stuid = stdid;
		this.parcentage = parcentage;
	}

	public String getName() {
		return name;
	}

	public int getStuid() {
		return stuid;
	}

	public double getParcentage() {
		return parcentage;
	}

	void setName(String name) {
		this.name = name;
	}

	void setParcentage(double parcentage) {
		this.parcentage = parcentage;
	}

	public static void main(String[] args) {

	}
}
