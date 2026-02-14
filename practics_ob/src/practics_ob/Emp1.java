package practics_ob;

import java.util.Scanner;

public class Emp1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		DEmp d2=new DEmp();
		
		d2.name=sc.next();
		d2.age=sc.nextInt();
		d2.salary=sc.nextDouble();
		d2.id=sc.nextInt();
		System.out.println(d2.name);
		System.out.println(d2.age);
		System.out.println(d2.salary);
		System.out.println(d2.id);
		
	}

}
