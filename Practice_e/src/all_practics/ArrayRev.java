package all_practics;

import java.util.Scanner;

public class ArrayRev {
	
	int a[]= new int[5];
	
	void acceptValue() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void Show() {
		for(int j=0;j<a.length;j++) {
			System.out.println(a[j]);
		}
	}
	
	void sortData() {
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
					int c=a[i];
					a[i]=a[j];
					a[j]=c;
				}
			}
		}
	}
	
	public static void main(String[] args) {
		ArrayRev a1 = new ArrayRev();
		a1.acceptValue();
		a1.sortData();
		a1.Show();
	}

}
