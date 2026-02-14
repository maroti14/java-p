package revision;

import java.util.Scanner;

public class Check3 {
	int a;
	public void add() {
		Scanner sc= new Scanner(System.in);
		a=sc.nextInt();
		if(a%3==0) {
			System.out.println("divisible by 3");
		}
		else {
			System.out.println("not divisible");
		}
	}
	public static void main(String[] args) {
		Check3 a1=new Check3();
		a1.add();
	}

}
