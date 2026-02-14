package array;

import java.util.Scanner;

public class Student {
	
	 String name;
	 double sal;
	
	
	void Add(Student a []) {
		Scanner sc=new Scanner(System.in);
		
		int i=0;
		while(i<a.length) {
			a[i]=new Student();
			System.out.println("Enter Name");
			a[i].name=sc.next();
			System.out.println("Enter Sal");
			a[i].sal=sc.nextDouble();
			i++;
		}
	}
	void show(Student a []) {
		int j=0;
		while(j<a.length) {
			System.out.println("Name ->"+a[j].name);
			System.out.println("Sal -> "+a[j].sal);
			j++;
		}
	}
	void Sort(Student a[]) {
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i].sal>a[j].sal) {
					double c=a[i].sal;
					a[i].sal=a[j].sal;
					a[j].sal=c;
				}
			}
		}
	}
}
