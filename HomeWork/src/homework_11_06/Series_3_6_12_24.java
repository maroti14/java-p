package homework_11_06;

public class Series_3_6_12_24 {
	
	int a;
	int b=a;
	
	void add() {
		for(a=0;a<=10;a++) {
			System.out.print(" " +b);
			b*=2;
		}
	}
	public static void main(String[] args) {
		Series_3_6_12_24 a1=new Series_3_6_12_24();
		a1.add();
	}

}
