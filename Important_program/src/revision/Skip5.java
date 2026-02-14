package revision;

public class Skip5 {
	void add() {
		int a=100;
		while(a>=55) {
			if(a%5!=0)
				System.out.println(a);
			a--;
		}
	}
	public static void main(String[] args) {
		Skip5 a1=new Skip5();
		a1.add();
	}

}
