package revision;

import java.util.Scanner;

public class Access_Employee {
	
	public static void main(String[] args) {
		Employee a1=new Employee();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name");
		a1.name=sc.next();
		a1.basic_sal=sc.nextDouble();
		a1.pf=(a1.basic_sal*12)/100;
		a1.pt=(a1.basic_sal*10)/100;
		a1.da=(a1.basic_sal*5)/100;
		a1.hra=(a1.basic_sal*8)/100;
		a1.tra=(a1.basic_sal*15)/100;
		
		a1.gross_sal=a1.basic_sal+a1.pf+a1.pt+a1.da+a1.tra+a1.hra;
		a1.net_sal=a1.gross_sal-(a1.pf+a1.pt);
		
		System.out.println("pf-->"+a1.pf);
		System.out.println("pf-->"+a1.pt);
		System.out.println("da-->"+a1.da);
		System.out.println("hra-->"+a1.hra);
		System.out.println("tra-->"+a1.tra);
		
		System.out.println("gross-->"+a1.gross_sal);
		System.out.println("net sal-->"+a1.net_sal);
	}

}
