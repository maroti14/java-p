package revision;

public class Fahrenheit {
	void add() {
		int f=10;
		int c=(f-32)*5/9;
		
		System.out.println(c);
	}
	public static void main(String[] args) {
		Fahrenheit a1=new Fahrenheit();
		a1.add();
	}

}
