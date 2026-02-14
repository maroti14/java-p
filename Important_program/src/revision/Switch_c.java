package revision;

import java.util.Scanner;

public class Switch_c {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter");
		int n=sc.nextInt();
		switch (n) {
		case 1:
			System.out.println("monday");
			break;
		case 2:
			System.out.println("tuse");
			break;
		case 3:
			System.out.println("ther");
			break;
		case 4:
			System.out.println("fri");
			break;
			default:
				System.out.println("nono");
		}
	}

}
