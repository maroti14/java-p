package all_practics;

public class Prime1 {
	int a;
	int b;
	int sum=0;
	
	void PrimeNum() {
		for(a=1;a<=100;a++) {
			for(b=2;b<=a;b++) {
				if(a%b==0)
					break;
			}
			if(a==b) {
				sum=sum+a;
//				System.out.println(a);
			}
			
		}
		System.out.println(sum);
	}
	public static void main(String[] args) {
		Prime1 a1 = new Prime1();
		a1.PrimeNum();
	}
}
