package string11;

import java.util.Scanner;

public class TestRev extends TestRevv  {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name");
		String name=sc.next();
		TestRevv t=new TestRevv();
		t.a1(name);
	}

}
