package exception;

public class Excep_1 {
	public static void main(String[] args) {
		System.out.println("start-->");
		int a=10;
		int b=0;
		try {
			System.out.println("a--->"+a);
			System.out.println("b--->"+b);
			int c=a/b;
			System.out.println("c-->"+c);
		}
		catch (ArithmeticException e) {
			e.printStackTrace();
//			System.out.println("----------------------------");
//			System.out.println(e.toString());
//			System.out.println("-----------------------------");
//			System.out.println(e.getMessage());
			System.out.println("end");
		}
	}

}



//package exception;
//
//import java.util.Scanner;
//
//public class Null_object {
//	public static void main(String[] args) {
//	String s=" ";
//	s= null;
//	Scanner sc=new Scanner(System.in);
//	System.out.println("enter s");
//	s=sc.next();
//	
//	try {
//		
//		System.out.println(s.length());
//	}
//	catch(NullPointerException e) {
//		e.printStackTrace();
//	}
//
//}
//}
