package com.tkapractics.Array;

public class SumOfElementArray {
	
	int a[]= {100,100};
	int sum=0;
	double avg;
	public void Sum() {
		for(int i=0;i<a.length;i++) {
			
			sum=sum+a[i];
			avg=sum/2;
			
		}
		System.out.println("avg = > "+avg);
	}
	
	public static void main(String[] args) {
		
		SumOfElementArray sumOfElementArray = new SumOfElementArray();
		sumOfElementArray.Sum();
	}

}
