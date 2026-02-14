package revision;

public class L53 {
	
	void add() {
		int a=1;
		while(a<=200) {
			if(a%5!=0&&a%3!=0)
				System.out.println(a);
			a++;
		}
	}
	
	public static void main(String[] args) {
		L53 a1=new L53();
		a1.add();
	}

}
