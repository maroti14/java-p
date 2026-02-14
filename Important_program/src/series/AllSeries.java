package series;

public class AllSeries {
	
	void Seri10To10000() {
		for(int i= 1 ;i<=10000;i=i*10) {
			System.out.print(" "+i);
		}
	}
	
	void S123454321() {
		for(int i=1,k=9;i<=9;i++,k--) {
			if(i<=5) 
				System.out.print(" "+i);
			else
				System.out.print(" "+k);
		}
	}
	
	void FabonicSeries() {
		int a=0,b=1,c=1;
		for(int i=1;i<=10;i++) {
			c=a+b;
			System.out.print(c+" ");
			a=b;
			b=c;
		}
	}
	
	public static void main(String[] args) {
		AllSeries a1 = new AllSeries();
//		a1.Seri10To10000();
//		a1.S123454321();
		a1.FabonicSeries();
	}

}
