package revision;

import java.util.Scanner;

public class Notdivisible7 {
	int a;
	public void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		if(a%7!=0) {
			System.out.println("not divisible");
		}
		else {
			System.out.println("divisiblee");
		}
		
	}
	public static void main(String[] args) {
		Notdivisible7 a1=new Notdivisible7();
		a1.add();
	}

}
