package array;

import java.util.Scanner;

public class EvenIndexElement {
	
	int a[]= {1,2,3,4,5,6,7,8,9,10};
	
	public void add() {
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				System.out.println(i);
			}
			
		}
	}
	public static void main(String[] args) {
		EvenIndexElement e1=new EvenIndexElement();
		e1.add();
	}
	
	

}
