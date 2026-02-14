package array;

import java.util.Iterator;

public class EindexEven {
	
	int a[]= {1,2,14,4,5,6,44,8,46,10};
	
	void add() {
		for(int i=0;i<a.length;i++) {
			if(i%2==0 && a[i]%2==0) {
				System.out.println("index ["+i+"]"+ "Element "+a[i]);
			}
		}
	} 
	
	public static void main(String[] args) {
		EindexEven e1=new EindexEven();
		e1.add();
	}
}
