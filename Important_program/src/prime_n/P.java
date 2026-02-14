package prime_n;

public class P {
	int sum=0;
	 void pri() {
		 int i,b;
		 int count=0;
		 for( i=1;i<=100;i++) {
			 for(b=2;b<=i;b++) {
				 if(i%b==0)
					 break;
			 }
			 if(i==b) {
//				 sum=sum+i;
				
				 System.out.println(i);
			 }
		 }
//		 System.out.println(sum);
	 }
	 public static void main(String[] args) {
		P a1=new P();
		a1.pri();
	}

}
