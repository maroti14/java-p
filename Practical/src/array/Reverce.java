package array;

public class Reverce {
	
	public static void main(String[] args) {
		int a=123;
		int n=0;
		int rev = 0;
		
		while(a>0) {
			n=a%10;
			rev=(rev*10)+n;
			a=a/10;
		}
		System.out.println(rev);
	}

}
