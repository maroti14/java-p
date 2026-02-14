package revision;

import java.util.Scanner;

public class D37 {
	int a;
	public void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		if(a%3==0&&a%5==0) {
			System.out.println("divisible 35");
		}
		else {
			System.out.println("not");
		}
	}
	public static void main(String[] args) {
		D37 a1=new D37();
		a1.add();
	}

}
