package revision;

import java.util.Scanner;

public class Max_n {
	int a,b,c;
	void add() {
		Scanner sc=new Scanner(System.in);
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		
		if(a>b&&a>c) {
			System.out.println("a is max numb");
		}
		else if(b>a&&b>c) {
			System.out.println("b is max num");
		}
		else {
			System.out.println("c is max no");
			
		}
	}
	public static void main(String[] args) {
		Max_n a1=new Max_n();
		a1.add();
	}

}
