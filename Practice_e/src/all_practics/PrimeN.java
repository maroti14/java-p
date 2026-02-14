package all_practics;

public class PrimeN {
	
	int a;
	int b;
	int sum=0;
	
	void CheckP() {
		for(a=1;a<=100;a++) {
			for(b=2;b<=a;b++) {
				if(a%b==0)
					break;
			}
			if(a==b)
				sum=sum+a;
				
		}
		System.out.println(sum);
	}
	public static void main(String[] args) {
		PrimeN a1 =new PrimeN();
		a1.CheckP();
	}

}
