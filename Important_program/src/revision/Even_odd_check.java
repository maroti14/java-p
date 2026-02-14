package revision;

import java.util.Scanner;

public class Even_odd_check {
	int a;
	
	public void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		if(a%2==0) {
			System.out.println("even");
		}
		else if (a%2!=0) {
			System.out.println("odd ");
			
		}
	}
	public static void main(String[] args) {
		Even_odd_check a1=new Even_odd_check();
		a1.add();
		
	}

}
