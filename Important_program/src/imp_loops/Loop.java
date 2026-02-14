package imp_loops;

public class Loop {
	public static void main(String[] args) {
		int sum=0;
		for(int a=1;a<=100;a++) {
			if(a%2!=0) {
				if(a>50) {
					sum=sum+a;
				}
			}
		}
		System.out.println(sum);
	}

}
