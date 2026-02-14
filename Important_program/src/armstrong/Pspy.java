package armstrong;

import java.util.Scanner;

public class Pspy {
	
	
	int a=22;
	
	
	int sum;
	int temp=a;
	int product;
	
//	int temp;
	
	public int summ() {
//		Scanner sc= new Scanner(System.in);
//		System.out.println("enter no");
//		a=sc.nextInt();
		
		while(a>0) {
		int n=a%10;
		sum=sum+n;
		a=a/10;

		}
		System.out.println("sum "+sum);
		return sum;
		
	}
	
	
	public int p() {
		a=temp;
		product=1;
		while(a>0) {
			int b=a%10;
			product=product*b;
			a=a/10;
		}
		System.out.println("produ "+product);
		return product;
	}
	
	void Check() {
		int finalsum=sum;
		int finalproduct=product;
		if(finalsum==finalproduct) {
			System.out.println("spy");
		}else {
			System.out.println("no");
		}
		
	}
	public static void main(String[] args) {
		Pspy a1=new Pspy();
//		int a=22;
		a1.summ();
		a1.p();
		a1.Check();
	}

}
