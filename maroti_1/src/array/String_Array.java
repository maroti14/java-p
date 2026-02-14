package array;

import java.util.Scanner;

public class String_Array {
	
	String a[]=new String[6];
	
	void String_value() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter value String");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.next();
		}
	}
	void show() {
		for(int j=0;j<a.length;j++) {
			System.out.print(a[j]);
		}
	}
	public static void main(String[] args) {
		String_Array s1=new String_Array();
		s1.String_value();
		s1.show();
	}

}
