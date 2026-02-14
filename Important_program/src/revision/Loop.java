package revision;

public class Loop {
	int a;
	int b;
	
	public Loop(int a,int b) {
		this.a=a;
		this.b=b;
		
	}
	public void add() {
		while(a<=b) {
			if(a%2==0)
			System.out.println(a);
			a++;
		}
	}
	public static void main(String[] args) {
		Loop a1= new Loop(1, 10);
		a1.add();
	}

}
