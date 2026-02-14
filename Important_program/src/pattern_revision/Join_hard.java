package pattern_revision;

import java.util.Scanner;

public class Join_hard {
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int n=sc.nextInt();
		
		for(int r=1;r<=n;r++) {
			for(int c=1;c<=n;c++) {
				if(c==r) {
					System.out.print("#");
				}else if(c==n-(r-1)){
					System.out.print("#");
				}else {
					System.out.print("*");
				}
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Join_hard a1=new Join_hard();
		a1.add();
	}

}
