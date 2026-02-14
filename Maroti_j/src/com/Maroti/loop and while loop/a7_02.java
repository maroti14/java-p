package com.Maroti;

public class a7_02 {
	public static void main(String[] args) {
		int a=100;
		
		while(a>=55) {
			if(a%5==0)
				continue;
			System.out.println(a);
			
			a--;
		}
	}

}
