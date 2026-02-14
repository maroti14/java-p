package com.tkapractics.Array;

public class IndexOddElementOdd {
	
	int a[]= {1,23,3,4,5,15,7,8,9,10};
	
	public void show() {
		for(int i=0;i<a.length;i++) {
			if(i%2!=0 && a[i]%2!=0) {
				System.out.println("index = > "+i+"  element = > "+a[i]);
			}
		}
	}
		public static void main(String[] args) {
			IndexOddElementOdd indexOddElementOdd = new IndexOddElementOdd();
			indexOddElementOdd.show();
		}
}
