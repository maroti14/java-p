package array;

public class OddindexElement {
	
	int a[]= {1,2,3,4,5,6,7,8,9,10,11};
	
	void oddIndexElement() {
		for(int i=0;i<a.length;i++) {
			if(i%2!=0) {
				System.out.println(a[i]);
			}
		}
	}
	
	public static void main(String[] args) {
		
		OddindexElement o1=new OddindexElement();
		o1.oddIndexElement();
	}

}
