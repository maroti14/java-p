package series;

public class Series_ {
	public void add() {
	
		int a=0;
		int b=2;
		int c=0;
	
		for(int i=2;i<10;i++) {
			c=a+b;
			a=b;
			b=c;
			System.out.print(c+" ");
			
		}
		
		
	}



}
