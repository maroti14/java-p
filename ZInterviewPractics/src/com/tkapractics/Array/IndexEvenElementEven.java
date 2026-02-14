package com.tkapractics.Array;

public class IndexEvenElementEven {
	
	int a[]= {2,2,3,4,5,6,16,8,20};
	
	public void show() {
		for(int i=0;i<a.length;i++) {
			if(i%2==0 && a[i]%2==0) {
				System.out.println("index = > "+i+"  Element = >"+a[i]);
			}
		}
	}
	
	public static void main(String[] args) {
		IndexEvenElementEven elementEven = new IndexEvenElementEven();
		elementEven.show();
	}

}
