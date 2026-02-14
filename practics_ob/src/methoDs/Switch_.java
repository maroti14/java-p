package methoDs;

import java.util.Scanner;

public class Switch_ {
	public void aaa() {
		int y;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		y=sc.nextInt();
		
		switch(y) {
		case 1:
			System.out.println("monday");
			break;
		case 2:
			System.out.println("tuseday");
			break;
		case 3:
			System.out.println("wedsaday");
			break;
		default:
				System.out.println("non");
		
		}
	}

}
