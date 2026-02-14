package homework_11_06;

public class Prime {
	int a;
	int b;
	void add() {
		
		for(int a=1;a<=100;a++) {
			for(b=2;b<=a;b++) {
				if(a%b==0)
					break;
			}
			
			if(a==b) {
				System.out.println(a);
			}
		}
		
	}
	
	public static void main(String[] args) {
		Prime p=new Prime();
		p.add();
	}

}
