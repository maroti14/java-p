package monday_06_05_2024;

public class g {
	public static void main(String[] args) {
		int sum=0;
		int a=40;
		do {
			if(a%2==0)
				sum=sum+a;
			a--;
		}while(a>=20);
		System.out.println(sum);
	}

}
