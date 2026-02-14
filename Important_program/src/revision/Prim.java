package revision;

import java.util.Scanner;

public class Prim {
	
	void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		int a=sc.nextInt();
		int count=0;
		for(int b=1;b<=a;b++) {
			if(a%b==0)
				count++;
		}
		if(count==2) {
			System.out.println("prim");
		}else {
			System.out.println("not prime");
		}
	}
	public static void main(String[] args) {
		Prim a1=new Prim();
		a1.add();
	}

}
