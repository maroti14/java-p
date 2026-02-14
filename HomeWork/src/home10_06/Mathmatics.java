package home10_06;

import java.util.Scanner;

public class Mathmatics {
	int a;
	int b;
	int c;
	
	
	int  addition(int a,int b) {
		return a+b;
	}
	int subtractin(int a,int b) {
		return a-b;
	}
	int multiplaction(int a,int b) {
		return a*b;
	}
	
	int division(int a,int b) {
		return a/b;
	}
	
	void show() {
		System.out.println("entter choice");
		System.out.println("Addtion-1");
		System.out.println("subtraction-2");
		System.out.println("multipliction-3");
		System.out.println("divisin-");
	}
	
	
	public static void main(String[] args) {
		Mathmatics a1=new Mathmatics();
		a1.show();
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no A-->");
		int a=sc.nextInt();
		System.out.println("enter no B-->");
		int b=sc.nextInt();
		System.out.println("enter chiceno");
		int choice=sc.nextInt();
		
		int result;
		
		switch(choice){
		
		case 1:
			result =a1.addition(a, b);
			System.out.println("addtion-->"+result);
			break;
		case 2:
			result=a1.subtractin(a, b);
			System.out.println("sub-->"+result);
			break;
		case 3:
			result =a1.multiplaction(a, b);
			System.out.println("multiplaction"+result);
			break;
		case 4:
			result=a1.division(a, b);
			System.out.println("divi-->"+result);
			break;
		default:
			System.out.println("invalid");
			
		}
		
		
	}

}
