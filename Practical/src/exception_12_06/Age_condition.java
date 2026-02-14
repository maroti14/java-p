package exception_12_06;

import java.util.InputMismatchException;
import java.util.Scanner;

public class  Age_condition  {
	int age;
	void Check() {
		try {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter Age");
			age=sc.nextInt();
			if(age<18) 
				throw new Age("you can not vote");
			else
				System.out.println("you can vote");
		}catch(InputMismatchException e) {
			System.out.println(e);
		}catch(Age e) {
			e.show();
		}
		
	}

}
