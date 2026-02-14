package array;

public class OddIndexOfSquare {
	
	int a[]= {13,2,3,4,5,6,7,8,9,10};
	
	void OddInndexSquare() {
		for(int i=0;i<a.length;i++) {
			if(a[i]%2!=0) {
				int b=i*i;
				System.out.println(b);
			}
		}
	}
	public static void main(String[] args) {
		OddIndexOfSquare c1=new OddIndexOfSquare();
		c1.OddInndexSquare();
	}
	
}
