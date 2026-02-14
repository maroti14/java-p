package examQuetion;

import java.util.Scanner;

public class Count_even_odd {
	
	int a;
	int count1,count2;
	void chickEven() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter number");
		int b=sc.nextInt();
		for(int a=1;a<=b;a++) {
			if(a%2==0) {
//				System.out.println("enven"+a);
				count1++;
			}else  {
//				System.out.println("odd "+a);
        		count2++;
			}
		}
		System.out.println("Even count "+count1);
		System.out.println("Odd count "+count2);
	}
	public static void main(String[] args) {
		Count_even_odd c1=new Count_even_odd();
		c1.chickEven();
	}

}
