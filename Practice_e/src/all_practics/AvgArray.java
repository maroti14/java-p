package all_practics;

import java.util.Scanner;

public class AvgArray {
	
	int a[]= new int[5];
	int sum=0;
	int avg;
	double Avg;
	
	void accept() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Number");
		for (int i = 0; i < a.length; i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void Show() {
		for (int i = 0; i < a.length; i++) {
			sum = sum+a[i];
			Avg=sum/5;
		}
		System.out.println("Avg = > "+Avg);
	}
	
	public static void main(String[] args) {
		AvgArray a1 = new AvgArray();
		a1.accept();
		a1.Show();
	}

}
