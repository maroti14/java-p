package methoDs;

import java.util.Scanner;

public class Student {
	public static void main(String[] args) {
		Student_ a1=new Student_();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name");
		
		a1.name=sc.next();
		System.out.println("city");
		a1.city=sc.next();
		a1.a=sc.nextInt();
		a1.b=sc.nextInt();
		a1.c=sc.nextInt();
		a1.d=sc.nextInt();
		System.out.println("total");
		a1.total=a1.a+a1.b+a1.c+a1.d;
		a1.per=a1.total*100/500;
		System.out.println(a1.total);
		System.out.println(a1.per);
		
		if(a1.per>=100&&a1.per<80) {
			System.out.println(a1.grade);
		}
		else if(a1.per>=80&&a1.per<50) {
			System.out.println(a1.grade);
		}
		else {
			System.out.println("fail");
		}
	}

}
