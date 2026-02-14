package monday_06_05_2024;

public class f {
	public static void main(String[] args) {
		int sum=0;
		for(int a=40;a>=20;a--) {
			if(a%2!=0)
				sum=sum+a;
			System.out.println(a);
		}
		System.out.println(sum);
	}

}
