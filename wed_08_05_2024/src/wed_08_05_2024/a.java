package wed_08_05_2024;

public class a {
	public static void main(String[] args) {
		int a=35;
		int sum=0;
		while(a<=75) {
			if(a%5==0)
				System.out.println(a);
				a++;
			sum=sum+a;
		}
		System.out.println("sum "+sum);
	}

}
