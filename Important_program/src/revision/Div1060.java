package revision;

public class Div1060 {
	void add() {
		int a=10;
		while(a<=60) {
			if(a%3==0&&a%5==0)
				System.out.println(a);
			a++;
			
		}
	}
	
	public static void main(String[] args) {
		Div1060 a1=new Div1060();
		a1.add();
	}

}
