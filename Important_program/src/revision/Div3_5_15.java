package revision;

import java.util.Scanner;

public class Div3_5_15 {
	int a;
	
	public void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		if(a%3==0&&a%5==0||a%15==0) {
			System.out.println("divisible 3 5 15");
		}
		else {
			System.out.println("not divisible 3 5 15");
		}
	}
	
	public static void main(String[] args) {
		Div3_5_15 a1=new Div3_5_15();
		a1.add();
	}

}
