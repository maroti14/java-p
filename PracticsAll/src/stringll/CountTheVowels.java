package stringll;

import java.util.Scanner;

public class CountTheVowels {
	
	String n;
	int count;
	
	void countVowel() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a ");
		n = sc.next();
		int len = n.length();
		int i =0;
		while(i<len) {
			char ch = n.charAt(i);
			i++;
			if(ch=='i' ||ch=='o'|| ch=='u'||ch=='e'||ch=='a') {
				count++;
			}
		}
		System.out.println("COunt vowel : "+count);
	}
	
	public static void main(String[] args) {
		CountTheVowels countTheVowels = new CountTheVowels();
		countTheVowels.countVowel();
	}

}
