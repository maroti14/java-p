package home_19_06;

public class SumEven {
	
	int sum=0;
	int a[]= {12,25,14,2,8};
	
	void add() {
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0)
				sum=sum+a[i];
		}
		System.out.println("--->"+sum);
	}
	public static void main(String[] args) {
		SumEven s1=new SumEven();
		s1.add();
	}

}
