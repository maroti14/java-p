package all_practics;

import java.util.Scanner;

public class ArraySort1 {
	
	int a[]= new int[5];
	
	
	void add() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			System.out.println(a[j]);
		}
	}
	
	void sortArray() {
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]<a[j]) {
					int c=a[i];
					a[i]=a[j];
					a[j]=c;
				}
			}
			System.out.println(" large Arrayh ==> "+a[0]);
		}
		show();
		
	}
	public static void main(String[] args) {
		ArraySort1 sort1 = new ArraySort1();
		sort1.add();
		sort1.sortArray();
//		sort1.show();
	}

}
