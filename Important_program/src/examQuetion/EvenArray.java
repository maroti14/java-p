package examQuetion;

import java.util.Scanner;

import pattern_.Even;

public class EvenArray {
	
	int a[]=new int [5];
	
	void add() {
		Scanner sc=new Scanner(System.in);
		
		for(int i=0;i<a.length;i++) 
		{
			System.out.println("Enter [ "+i+" ] index value");
			int no=sc.nextInt();
			if(no%2==0)
			{
				a[i]=no;	
			}	
			else
			{
				i--;
			}
				
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			System.out.println(a[j]);
		}
	}
	public static void main(String[] args) {
		EvenArray a1=new EvenArray();
		a1.add();
		a1.show();
		}

}
