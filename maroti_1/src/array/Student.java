package array;

import java.util.Scanner;

public class Student {
	
	String name;
	int roll;
	
	public void Accept(Student a[]) {
		Scanner sc= new Scanner(System.in);
		int i=0;
		while(i<a.length) {
			a[i]=new  Student();
			System.out.println("enter name");
			a[i].name=sc.next();
			System.out.println("enter roll");
			a[i].roll=sc.nextInt();
			i++;
		}
	}
	public void Show(Student a[]) {
		int b=0;
		while(b<a.length) {
			System.out.println("name===> "+a[b].name);
			System.out.println("roll===> "+a[b].roll);
			b++;
		}
	}
	

}
