package array;

import java.util.Scanner;

public class Employee {
	
	String name;
	double salary;
	
	public  void accept_Value(Employee e[]) {
		Scanner sc=new Scanner(System.in);
		int k=0;
		while(k<e.length) {
			e[k]=new Employee();
			System.out.println("enter name");
			e[k].name=sc.next();
			System.out.println("enter sal");
			e[k].salary=sc.nextDouble();
			k++;
		}
	}
	void  show(Employee e[]) {
		int d=0;
		while(d<e.length) {
			System.out.println("name-->"+e[d].name);
			System.out.println("salary-->"+e[d].salary);
			d++;
		}
	}
	
	void sortsalary(Employee e[]) {
		for(int i=0;i<e.length;i++) {
			for(int j=i+1;j<e.length;j++) {
				if(e[i].salary>e[j].salary) {
					double c=e[i].salary;
					e[i].salary=e[j].salary;
					e[j].salary=c;
				}
			}
		}
	}
	

}
