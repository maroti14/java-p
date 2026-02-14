package digit;

import java.util.Scanner;

public class DigitAllProgram {
	
	int  num;
	int count =0;
	int sum =0;
	int temp=0;
	
	
	
	 int countAllDigit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter A Number");
		num = sc.nextInt();
		while(num>0) {
			temp=num%10;
			count++;
			num=num/10;
		}
		return count;
	}
	 
	 void evenDigit() {
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter A Number");
		 num= sc .nextInt();
		 while(num>0) {
			 temp =num%10;
			 if(temp%2==0) {
				 System.out.println("Even Number : "+temp);
				 
			 }
			 num=num/10;
		 }
	 }
	 
	void eventDigitSquare() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		num = sc.nextInt();
		while(num>0) {
			int n = num%10;
			if(n%2==0) {
				int square= n*n;
				System.out.println("Square Event Number : "+square);
			}
			num =num/10;
		}
	}
	
	void evenDigitCube() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		num = sc.nextInt();
		while(num>0) {
			int c = num%10;
			if(c%2==0) {
				int cube = c*c*c;
				System.out.println("EVent Cube : "+cube);
			}
			num= num/10;
		}
		
	}
	
	void evenDigitSum() {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter Number");
		num = sc.nextInt();
		while(num>0) {
			int n = num%10;
			if(n%2==0) {
				sum= sum+n;
		
			}
			num=num/10;
		}
		System.out.println("total Event Number Sum : "+sum);
	}
	
	void oddDigit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number");
		num = sc.nextInt();
		while(num>0) {
			int a = num%10;
			if(a%2!=0) {
				System.out.println("Odd Digit : "+a);
				count ++;
				
			}
			
		num =num/10;
		}
//		System.out.println("Odd Digit : "+a);
		System.out.println("count odd "+count);
	}
	
	void oddDigitSquare() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		num = sc.nextInt();
		while(num>0) {
			int c = num%10;
			if(c%2!=0) {
				int sq = c*c;
				System.out.println("sq : "+sq);
			}
			num=num/10;
		}
	}
	
	void oddDigitCube() {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter a Number");
		num = sc.nextInt();
		while(num>0) {
			int n = num%10;
			if(n%2!=0) {
				
				int c = n*n*n;
				System.out.println(" oddDigit Cube : "+c);
			}
			num=num/10;
		}
	}
	
	void oddDigitSum() {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter a Number");
		num = sc.nextInt();
		while(num>0) {
			int n = num%10;
			if(n%2!=0) {
				sum=sum+n;
			}
			num=num/10;
		}
		System.out.println("Odd Digit Sum : "+sum);
	}
	 
	 
	
public static void main(String[] args) {
		DigitAllProgram program = new DigitAllProgram();
//		 int a= program.countAllDigit();
//		 System.out.println("count "+a);
//		program.evenDigit();
//		program.eventDigitSquare();
//		program.evenDigitCube();
		
//		program.evenDigitSum();
//		program.oddDigit();
//		program.oddDigitSquare();
//		program.oddDigitCube();
//		program.oddDigitSum();
	}

}
