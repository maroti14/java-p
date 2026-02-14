package home_19_06;

public class Square_Odd {
	
//	int a[]=new int[7];
	int a[]= {12,4,2,5};
	int b;
	
	void Element() {
		for(int i=0;i<a.length;i++) {
			if(i%2!=0)
				a[i]=a[i]*a[i];
				System.out.println(a[i]);
		}
	}
	
	public static void main(String[] args) {
		Square_Odd s1=new Square_Odd();
		s1.Element();
	}

}
