package exception;

//import java.util.Scanner;

public class Null_object {
	public static void main(String[] args) {
	String s="";
	s= null;
//	Scanner sc=new Scanner(System.in);
//	System.out.println("enter s");
//	s=sc.next();
	
	try {
		
		System.out.println(s.length());
	}
	catch(NullPointerException e) {
		e.printStackTrace();
	}

}
}
