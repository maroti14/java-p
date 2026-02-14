package array;

import java.util.Scanner;

public class Sort1 {
	
	int a []=new int [5];
	
	public void Accept() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0; i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	public void Show() {
		for(int j=0;j<a.length;j++) {
			System.out.print(a[j]+" ");
		}
	}
	
	public void Sort() {
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]<a[j]) {
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
			
		}
		System.out.println("Min "+a[1]);
	}
	
	public static void main(String[] args) {
		Sort1 a1 = new Sort1();
		
		a1.Accept();
		a1.Sort();
		a1.Show();
	}

}
