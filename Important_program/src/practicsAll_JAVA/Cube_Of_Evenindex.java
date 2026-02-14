package practicsAll_JAVA;

import java.util.Scanner;

public class Cube_Of_Evenindex {
	
	int a []= new int [6];
	
	void Accept() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void Show() {
		for(int j=0;j<a.length;j++) {
			if(a[j]%2==0) {
				int b = a[j]*a[j]*a[j];
				System.out.println("Cube Of Even number -> "+b);
			}
				 
		}
	}
	public static void main(String[] args) {
		Cube_Of_Evenindex a=new Cube_Of_Evenindex();
		a.Accept();
		a.Show();
	}
}
