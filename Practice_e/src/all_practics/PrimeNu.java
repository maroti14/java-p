package all_practics;

public class PrimeNu {
	
	int a;
	int b;
	int sum=0;
	
	public void allPrime() {
		for(a=1;a<=100;a++) {
			for(b=2;b<a;b++) {
				if(a%b==0)
					break ;
			}
			if(a==b) {
				
//				sum=sum+a;
				System.out.println(a);
			}
			
		}
//		System.out.println(sum);
	}
	public static void main(String[] args) {
		PrimeNu nu = new PrimeNu();
		nu.allPrime();
	}

}
