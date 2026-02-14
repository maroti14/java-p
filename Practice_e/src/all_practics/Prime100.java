package all_practics;

public class Prime100 {
	
	int i;
	int j;
	
	void Check() {
		for(i=1;i<=100;i++) {
			for(j=2;j<=i;j++) {
				if(i%j==0)
					break;
			}
			if(i==j) {
				System.out.println(i);
			}
		}
	}
	public static void main(String[] args) {
		Prime100 a=new Prime100();
		a.Check();
	}

}
