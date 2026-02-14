package revision;

public class Access_Addition {
	
	int a;
	int b;
//	int c;
	
	void pass(int a,int b) {
		this.a=a;
		this.b=b;
	}
	void add() {
		int c=a+b;
		System.out.println("Addition-->"+c);
	}
	

}
