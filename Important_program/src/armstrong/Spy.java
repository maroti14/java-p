package armstrong;

public class Spy {
	int a=22;
	int sum=0;
	int pro;
	
	
	public int sum() {
	//	a=1234;
		
		while(a>0) {
			int b=a%10;
			sum=sum+b;
			a=a/10;
		}
		System.out.println(sum);
		return sum;
		
	}
	
	public int pro() {
//		a=1234;
		pro=1;
		
		while(a>0) {
			int d=a%10;
			pro=pro*d;
			a=a/10;
		}
		System.out.println(pro);
		return pro;
	}
	
	public void check() {
		int finalsum=sum();
		int finalProd=pro();
		if(finalsum==finalProd) {
			System.out.println("spy");
		}
		else {
			System.out.println("not");
		}
		
	}
	public static void main(String[] args) {
		Spy a1= new Spy();
		a1.check();
//		a1.check();
	}
	
}

