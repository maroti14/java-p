package practicle_11_06;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		TestException t=new TestException();
		
		try {
			Scanner sc=new Scanner(System.in);
			System.out.println("check agee..");
			int age =sc.nextInt();
			t.ValidAge(age);
		}catch(InvalidAgeException e) {
			System.out.println(e.getMessage());
		}
		
		
	}

}
