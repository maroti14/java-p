package pattern_revision;

import java.util.Scanner;

public class Hard1 {
	  
	void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter number");
		int n=sc.nextInt();
		for(int r=1;r<=n;r++) {
			for(int c=1;c<=n;c++) {
				if(c==n-(r-1)) {
					System.out.print("#");
				}else {
					System.out.print("*");
				}
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Hard1 a1=new Hard1();
		a1.add();
	}

}
