package practics;

import java.util.Scanner;

public class EvenIndexElement {
	
	int a []= new int [5];
	
	
	public void accpetNo() {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter Number");
		
		for(int i =0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	public void show() {
		for(int j=0;j<a.length;j++) {
			if(a[j]%2==0) {
				System.out.println("Event Elemt : "+j);
			}
		}
		
		
	}
	
	public static void main(String[] args) {
		EvenIndexElement element = new EvenIndexElement();
		
		element.accpetNo();
		element.show();
	}

}
