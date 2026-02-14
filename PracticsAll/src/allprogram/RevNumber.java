package allprogram;

import java.util.Scanner;

public class RevNumber {
	
	int num ;
	int rev;
	int temp;
	
	void rev() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number");
		num = sc.nextInt();
		temp=num;
		while(num>0) {
			int n = num%10;
			rev = (rev*10)+n;
			num=num/10;
		}
		if(temp ==rev) {
			System.out.println("Palindrom");
		}else {
			System.out.println("Not Palindrom");
		}
		
		
	}
			
		
	
	public static void main(String[] args) {
		RevNumber number = new RevNumber();
		number.rev();
	}

}
