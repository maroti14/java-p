package all_practics;

import java.util.Scanner;

public class CheckP {
	
	int a;
	int b;
	int count;
	
	void CheckPr() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enetre Num");
		b=sc.nextInt();
		
		for(a=1;a<=b;a++) {
			if(b%a==0)
				count++;
		}
		if(count==2)
			System.out.println("Prime Number");
		else
			System.out.println("Not Prime");
		
	}
	
	public static void main(String[] args) {
		CheckP a=new  CheckP();
		a.CheckPr();
	}

}
