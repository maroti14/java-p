
package cj_new;

import java.util.Scanner;

public class empl {
	public static void main(String[] args) {
		employee s3=new employee();
		Scanner sc =new Scanner(System.in);
		System.out.println("enter name");
		s3.name=sc.nextLine();
		System.out.println("enter basic salary");
		s3.basic_salary=sc.nextDouble();
//		s3.pf=sc.nextInt();
//		s3.pt=sc.nextInt();
//		s3.da=sc.nextInt();
//		s3.tra=sc.nextInt();
//		s3.hra=sc.nextInt();
		System.out.println("pf");
		s3.per=s3.basic_salary*12%10000;
		System.out.println(s3.per);
		System.out.println(s3.basic_salary);
		
	}

}
