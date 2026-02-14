package practics_ob;

import java.util.Scanner;

public class Pstuden {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Pstudent d1=new Pstudent();
		System.out.println("enter name");
		d1.name=sc.next();
		d1.sub1=sc.nextInt();
		d1.sub2=sc.nextInt();
		d1.sub3=sc.nextInt();
		d1.sub4=sc.nextInt();
		System.out.println("total");
		
		d1.total=d1.sub1+d1.sub2+d1.sub3+d1.sub4;
		System.out.println(d1.total);
		d1.per=d1.total*100/500;
		System.out.println(d1.per);
		if(d1.per>90) {
			System.out.println("a");
	
		}else if(d1.per>=90&& d1.per<=80) {
			System.out.println("a");
		}else if(d1.per>50&&d1.per<=79) {
			System.out.println("b");
		}else {
			System.out.println("fail");
		}
		
		
		}
		
}


