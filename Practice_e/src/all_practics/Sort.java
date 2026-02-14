package all_practics;

import java.util.Scanner;

public class Sort {
	
	String name;
	double sal;
	
	public void accept_Val(Sort e[]) {
		Scanner sc = new Scanner(System.in);
		int k=0;
		while(k<e.length) {
			e[k]=new Sort();
			System.out.println("Enter name");
			e[k].name=sc.next();
			System.out.println("Enter Sal");
			e[k].sal=sc.nextDouble();
			k++;
		}
	}
	
	void show(Sort e[]) {
		int i=0;
		while(i<e.length) {
			System.out.println(e[i].name);
			System.out.println(e[i].sal);
			i++;
		}
	}
	
	void sortSalary(Sort e[]) {
		for(int i=0;i<e.length;i++) {
			for(int j=i+1;j<e.length;j++) {
				if(e[i].sal>e[j].sal) {
					double a=e[i].sal;
					e[i].sal=e[j].sal;
					e[j].sal=a;
				}
			}
		}
	}

}
