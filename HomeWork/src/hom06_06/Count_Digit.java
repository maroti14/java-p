package hom06_06;

public class Count_Digit {
	
	int a;
	int n;
	int count=0;
	
	int  countDigit(int a) {
		while(a>0) {
			
			n=a%10;
			a=a/10;
			count++;
			
			
		}
		return count;
	}
	public static void main(String[] args) {
		Count_Digit a1=new Count_Digit();
//		a1.countDigit(123456);
		
		int b=a1.countDigit(1234567890);
		System.out.println(b);
	}

}
