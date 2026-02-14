package all_practics;

import java.util.Scanner;

public class Mathmatics {
	
	Scanner sc=new Scanner(System.in);
	
	int a;
	int b;
	int y;
	
	
	int Addition() {
		return a+b;
	}
	
	int Sub() {
		return a-b;
	}
	
	int Mul() {
		return a*b;
	}
	
	int Div() {
		return a/b;
	}
	
	public  void Add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter A ");
		 a=sc.nextInt();
		System.out.println("enter B ");
		 b=sc.nextInt();
		System.out.println("Enter Opetion");
		 y=sc.nextInt();
		
		int result;
		
		switch(y) {
		case 1:
			result =Addition();
			System.out.println("Addition - > "+result);
			break;
		case 2:
			result =Sub();
			System.out.println("Sub - > "+result);
			break;
		case 3:
			result=Mul();
			System.out.println("Mul - > "+result);
			break;
		case 4:
			result =Div();
			System.out.println("Div - > "+result);
			default:
			System.out.println("Erorr");
		}
	}
	
	public static void main(String[] args) {
		Mathmatics a1=new Mathmatics();
		a1.Add();
	}
	
}
