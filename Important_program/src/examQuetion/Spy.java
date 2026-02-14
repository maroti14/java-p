package examQuetion;

public class Spy {
	
	int a=22;
	int sum=0;
	int p;
	int temp=a;
	
	int summ() {
		while(a>0) {
			int b=a%10;
			sum=sum+b;
			a=a/10;
		}
		System.out.println("sum"+sum);
		return sum;
		
	}
	
	int product() {
		a=temp;
		p=1;
		while(a>0) {
			int d=a%10;
			p=p*d;
			a=a/10;
		}
		System.out.println("p-->"+p);
		return p;
	}
	
	void check() {
		int finalsum=summ();
		int funalproduct=product();
		if(finalsum==funalproduct) {
			System.out.println("spy");
		}else {
			System.out.println("not");
		}
		
	}
	public static void main(String[] args) {
		Spy a1= new Spy();
//		a1.summ();
//		a1.product();
		a1.check();
		
		}

}
