package pattern_revision;

import java.util.Scanner;

public class Copy_hard2 {
	void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		int n=sc.nextInt();
		
		for(int r=1;r<=n;r++) {
			for(int c=1;c<=n;c++) {
				if(c==1) {
					System.out.print(" "+"#");
				}else if(c==5) {
					System.out.print(" "+"#");
				}
				else {
					System.out.print(" "+"*");
				}
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Copy_hard2 a1=new Copy_hard2();
		a1.add();
	}

}
