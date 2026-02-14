package pract_control;

import java.util.Scanner;

public class Loop_mark {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int sub1=sc.nextInt();
		int sub2=sc.nextInt();
		int sub3=sc.nextInt();
		int sub4=sc.nextInt();
		int total=sub1+sub2+sub3+sub4;
		int per=total*100/500;
		System.out.println(total);
		System.out.println(per);
		
		if(per>=90&&per<80) {
			System.out.println("a");
		}else if(per>=80&&per<70) {
			System.out.println("b");
			
		}else if(per>=60&&per<35) {
			System.out.println("c");
			
		}else {
			System.out.println("d");
		}
	}
}
