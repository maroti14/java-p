package pract_control;

public class Summethod {
	
	int a;
	int b;
	int sum;
	
	public Summethod(int a,int b,int sum) {
		this.a=a;
		this.b=b;
		this.sum=sum;
	
	}
	
	void dis() {
		while(a<=b) {
			sum=sum+a;
			a++;
			
		}
		System.out.println(sum);
	}

}
