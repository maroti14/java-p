package string;

import java.util.Scanner;

public class Vowel {
	String str1;
	int count;
	public void Vowel() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter String");
		str1=sc.nextLine();
		int len=str1.length();
		int a=0;
		while(a<len) {
			char ch=str1.charAt(a);
			a++;
			if(ch=='a' || ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				count++;
			}
			
		}
		System.out.println(" count "+count);
		
	}
	public static void main(String[] args) {
		Vowel v1=new Vowel();
		
		v1.Vowel();
	}

}
