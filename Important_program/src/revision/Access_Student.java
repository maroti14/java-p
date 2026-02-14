package revision;

import java.util.Scanner;

public class Access_Student {
	public static void main(String[] args) {
		Student a1=new Student();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name");
		a1.name=sc.next();
		System.out.println("enter mark");
		a1.a=sc.nextInt();
		a1.b=sc.nextInt();
		a1.c=sc.nextInt();
		a1.d=sc.nextInt();
		a1.e=sc.nextInt();
		
		a1.total=a1.a+a1.b+a1.c+a1.d+a1.e;
		a1.per=a1.total*100/500;
		System.out.println("total mark-->"+a1.total);
		System.out.println("per-->"+a1.per);
		if(a1.per<=100&&a1.per>80) {
			System.out.println("A");
		}else if(a1.per<=80&&a1.per>60) {
			System.out.println("B");
		}else if(a1.per<=60&&a1.per>40) {
			System.out.println("C");
		}
		else {
			System.out.println("fail");
		}
	}

}
