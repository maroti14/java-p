package revision;

import java.util.Scanner;

public class Max_num {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		if(a>b) {
			System.out.println("max a no " +a);
		}
		
		else if(b>a) {
			System.out.println("max b no "+b);
		}
	}

}
