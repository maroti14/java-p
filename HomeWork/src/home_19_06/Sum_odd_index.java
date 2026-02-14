package home_19_06;

public class Sum_odd_index {
	
	int sum=0;
	
	int a[]= {15,2,4,4,5};
	
	void add() {
		for(int i=0;i<a.length;i++) {
			if(i%2!=0)
				sum=sum+i;
		}
		System.out.println(sum);
	}
	
	public static void main(String[] args) {
		Sum_odd_index s1=new Sum_odd_index();
		s1.add();
	}

}
