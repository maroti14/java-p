package array;

public class SumArray {
	
	int a[]= {1,2,3,4,5};
	int sum=0;
	int product=1;
	
	void sum() {
		for(int i = 0;i<a.length;i++) {
			int n=a[i]%10;
//			sum=sum+n;
			product=product*n;
			a[i]=a[i]/10;
		}
//		System.out.println("sum "+sum);
		System.out.println("product "+product);
	}
	public static void main(String[] args) {
		SumArray s1=new SumArray();
		s1.sum();
	}
}
