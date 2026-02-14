package imp_loops;

public class Prime_loop {
	void prime_num() {
		for(int i=1;i<=100;i++) {
			if(checkp(i)==true)
				System.out.println(i+" ,");
		}
	}
	boolean checkp(int i) {
		boolean b=true;
		if(i<2) {
			b=false;
		}
		for(int j=2;j<=i;j++)
			if(i%j==0) {
				b=false;
				break;
			}
		return b;
		
	}

}
