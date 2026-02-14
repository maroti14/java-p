package examQuetion;

public class Count_Digit {
	int a=123456789;
	int count=0;
	
	public int add() {
		while(a>0) {
			int b=a%10;
			count++;
			a=a/10;
			
			
			
		}
		return count;
	}
	public static void main(String[] args) {
		Count_Digit c1=new Count_Digit();
		c1.add();
		
		int b=c1.add();
		System.out.println("b===>"+b);
	}

}
