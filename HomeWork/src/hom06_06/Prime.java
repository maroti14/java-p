package hom06_06;

public class Prime {
	
	int a;
	int b;
	int count;
	int sum=0;
	
	void Check() {
		for(a=1;a<=100;a++) {
			for(b=2;b<=a;b++) {
				if(a%b==0)
					break;
			}
			if(a==b) {
				sum=sum+a;
				
			}
		}
		System.out.println(sum);
		
	}
	public static void main(String[] args) {
		Prime a1=new Prime();
		a1.Check();
	}

}
