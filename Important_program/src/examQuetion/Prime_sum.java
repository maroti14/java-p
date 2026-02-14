package examQuetion;

public class Prime_sum {
	
	int a;
	int b;
	int sum;

	
	
	void primesum() {
		for(a=1;a<=100;ai++) {
			for(b=2;b<=a;b++) {
				if(a%b==0)
					break;
			}
			if(a==b){
				sum=sum+a;
				System.out.println("sum"+sum);
			}
		}
	}
	public static void main(String[] args) {
		Prime_sum p1=new Prime_sum();
		p1.primesum();
	}

}
