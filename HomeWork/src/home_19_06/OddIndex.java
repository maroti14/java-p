package home_19_06;

public class OddIndex {
	
	int a[]= {12,45,78,96,25,4};
	
	void OddIndex() {
		for(int i=0;i<a.length;i++) {
			if(i%2!=0)
				System.out.println(i);
		}
	}
	public static void main(String[] args) {
		OddIndex o1=new OddIndex();
		
		o1.OddIndex();
	}

}
