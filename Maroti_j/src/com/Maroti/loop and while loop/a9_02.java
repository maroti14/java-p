package com.Maroti;

public class a9_02 {
	public static void main(String[] args) {
		int a=300;
		do {
			if(a%5==0)
				continue;
			System.out.println(a);
			a++;
		}while(a<1055);
	}

}
