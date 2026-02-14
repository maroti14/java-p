package loop;

public class k {
	public static void main(String[] args) {
		int a=150;
		while(a<=250) {
			int b=a*a*a;
			if(a%5==0)
				System.out.println(b);
			a++;
		}
	}

}
