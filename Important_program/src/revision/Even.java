package revision;

public class Even {
	void add() {
		int a=1;
		while(a<=20) {
			if(a%2==0)
				System.out.println(a);
			a++;
		}
	}
	public static void main(String[] args) {
		Even a1=new Even();
		a1.add();
	}

}
