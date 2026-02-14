package exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class My{
	
	public void check() {
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("enter no");
			int age=sc.nextInt();
			if(age<18)
				throw new Myexception("you dont vote");
			else
				System.out.println("you can vote");
		}catch(InputMismatchException e) {
			System.out.println(e);
		}catch(Myexception e) {
			e.show();
		}
		
	}
}
