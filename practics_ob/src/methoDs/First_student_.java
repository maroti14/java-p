package methoDs;

import java.util.Scanner;

public class First_student_ {
	public static void main(String[] args) {
		First_student a1=new First_student();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name");
		a1.name=sc.next();
		System.out.println("city");
		a1.city=sc.next();
		System.out.println("mark");
		a1.a=sc.nextInt();
		a1.b=sc.nextInt();
		a1.c=sc.nextInt();
		a1.d=sc.nextInt();
		a1.e=sc.nextInt();
		
		a1.total=a1.a+a1.b+a1.c+a1.d+a1.e;
		a1.per=a1.total*100/500;
		System.out.println("total-->"+a1.total);
		System.out.println("per-->"+a1.per);
		
		if(a1.per>70&&a1.per<=100) {
			System.out.println("a");
		}
		else if(a1.per>=50&&a1.per<=70) {
			System.out.println("b");
		}
		else {
			System.out.println("c");
		}
		
		
	}

}
