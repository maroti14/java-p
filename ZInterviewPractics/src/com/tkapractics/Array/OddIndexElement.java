package com.tkapractics.Array;

public class OddIndexElement {
	
	int a[]=  {1,2,3,4,5,6,7,8,9,10};
	
	public void oddIndexElement() {
		for(int i=0;i<a.length;i++) {
			if(i%2!=0) {
				System.out.println("index = > "+i+"  element = > "+a[i]);
			}
		}
	}
	
	public static void main(String[] args) {
		OddIndexElement oddIndexElement = new OddIndexElement();
		oddIndexElement.oddIndexElement();
	}

}
