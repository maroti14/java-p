package revision_series;

public class Even {
	int a=1;
	void Even() {
		while(a<=20) {
			if(a%2==0)
				System.out.print(" "+a);
			a++;
		}
	}
	public static void main(String[] args) {
		Even a1=new Even();
		a1.Even();
	}

}
