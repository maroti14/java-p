package revision;

import java.util.Scanner;

public class Swi {
	int a;
	void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		switch(a) {
		case 1:
			System.out.println("jan");
			break;
		case 2:
			System.out.println("feb");
			break;
		case 3:
			System.out.println("mar");
			break;
		case 4:
			System.out.println("april");
			break;
		    default:
		    	System.out.println("invalid");
		    	break;
		}
	}
	public static void main(String[] args) {
		Swi a1=new Swi();
		a1.add();
	}

}
