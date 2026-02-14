package practics;

import java.util.Scanner;

public class SquareOddElement {
	
	int a[] = new int [6];
	
	
	public void acceptNo() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no");
		for(int i =0;i<a.length;i++) {
			a[i]=sc.nextInt();
			
		}
	}
	
	void show() {
		for(int j =0;j<a.length;j++) {
			if(j%2!=0) {
				int b = a[j]*a[j];
				System.out.println("index : "+j+"  element : "+b);
			}
		}
	}
	
	public static void main(String[] args) {
		SquareOddElement element = new SquareOddElement();
		element.acceptNo();
		element.show();
	}

}
