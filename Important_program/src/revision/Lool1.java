package revision;

public class Lool1 {
	int a;
	int b;
	public Lool1(int a,int b) {
		this.a=a;
		this.b=b;
	}
	public void d1() {
		while(a>=b) {
			System.out.println(a);
			a--;
		}
	}
	public static void main(String[] args) {
		Lool1 a1= new Lool1(45, 2);
		a1.d1();
	}

}
