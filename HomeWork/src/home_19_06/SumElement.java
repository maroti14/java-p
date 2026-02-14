package home_19_06;

public class SumElement {
	int sum=0;
	
	int b[]= {12,14,25,36};
	
	void add() {
		for(int i=0;i<b.length;i++) {
			sum=sum+b[i];
		}
		System.out.println("sum-->"+sum);
	}
	public static void main(String[] args) {
		SumElement s=new SumElement();
		s.add();
	}

}
