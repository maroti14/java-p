package practicsAll_JAVA;

import java.util.Scanner;

public class Average_Array_ {
	
	int a[]=new int[4];
	int sum=0;
	double avg;
	
	void Accept() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void Show() {
		for(int j=0;j<a.length;j++) {
			
			sum=a[j]+a[j];
			avg=sum/4;
		}
		System.out.println("Aveg - > "+avg);
	}
	
	public static void main(String[] args) {
		Average_Array_ a=new Average_Array_();
		a.Accept();
		a.Show();
	}

}
