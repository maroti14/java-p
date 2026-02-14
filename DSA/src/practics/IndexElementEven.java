package practics;

public class IndexElementEven {
	
	public static void main(String[] args) {
//		int a[]= {2,3,5,7,8,9,6,3,2,4};
		int a[]= {1,2,3,4,5,6};
		int sum =0;
		IndexElementEven.sumEventElemt(a, sum);
//		IndexElementEven.sumArrayElemt(a, sum);
//		IndexElementEven.show(a);
//		IndexElementEven.odd(a);
	}
	
	static void show(int []num) {
		for(int i =0;i<num.length;i++) {
			if(i%2==0&&num[i]%2==0) {
				System.out.println("index : "+i+" element : "+num[i]);
			}
		}
	}
	
	static void odd(int []num) {
		for(int i =0;i<num.length;i++) {
			if(i%2!=0&&num[i]%2!=0) {
				System.out.println("Index : "+i+" elemnt : "+num[i]);
			}
		}
	}
	
	static void sumArrayElemt(int []n,int sum) {
//		int sum =0;
		for(int i =0;i<n.length;i++) {
			sum = n[i]+n[i];
		
			
		}
		System.out.println("Sum : "+sum);
	}
	
	static void sumEventElemt(int num[],int sum) {
		for(int i =0;i<num.length;i++) {
			if(num[i]%2==0) {
				sum = num[i]+num[i];
			}
		}
		System.out.println(sum);
	}
	
	
	

}
