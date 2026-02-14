package allprogram;

public class PrimeNumber100 {
	
	int i;
	int j;
	
	void prime100() {
		for(i =1;i<=100;i++) {
			for(j=2;j<=i;j++) {
				if(i%j==0)
					break;
			}
			if(i==j)
				System.out.println(i);
		}
	}
	
	public static void main(String[] args) {
		PrimeNumber100 number100 = new PrimeNumber100();
		number100.prime100();
	}

}
