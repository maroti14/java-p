package methoDs;

import java.util.Scanner;

public class Employee {
	public static void main(String[] args) {
		Employee_ a1=new Employee_();
		Scanner sc=new Scanner(System.in);
		System.out.println("name");
		a1.name=sc.next();
		System.out.println("enter sal");
		a1.salary=sc.nextDouble();
		a1.pf=(a1.salary*12)/100;
		a1.pt=(a1.salary*10)/100;
		a1.tra=(a1.salary*15)/100;
		a1.hra=(a1.salary*8)/100;
		System.out.println("pt");
	
		System.out.println(a1.pt);
		System.out.println("tra");
		System.out.println(a1.tra);
		System.out.println("hra");
		System.out.println(a1.hra);
		System.out.println("pf");
		System.out.println(a1.pf);
		
		a1.gross_sal=a1.salary+a1.pf+a1.pt+a1.tra+a1.hra;
		a1.net_sal=a1.gross_sal-(a1.pf+a1.pt);
		System.out.println("gross");
		System.out.println(a1.gross_sal);
		System.out.println("net");
		System.out.println(a1.net_sal);
		
	}

}
