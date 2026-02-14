package revision_series;

public class Odd {
	int a=1;
	void add() {
		do {
			if(a%2!=0)
				System.out.print(" "+a);
			a++;
		}while(a<=20);
	}
	public static void main(String[] args) {
		Odd a1= new Odd();
		a1.add();
	}

}
