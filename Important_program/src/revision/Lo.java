package revision;

public class Lo {
	int sum=0;
	void add() {
		for(int a=1;a<=20;a++) {
			if(a%3==0) 
				System.out.println(a);
//				System.out.println(a);
//				sum=sum+a;
		}
		
	}
	public static void main(String[] args) {
		Lo a1=new Lo();
		a1.add();
	}
	

}
