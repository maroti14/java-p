package revision;

public class Prime {
	
	void noOfPrime() {
		for(int i=1;i<=100;i++) {
			if(checkPrime(i)==true)
			System.out.print(i+",");
		}
	}

	
   boolean checkPrime(int i) {
	   boolean b=true;
	   if(i<2) {
		   b=false;
	   }
	   for(int j=2;j<=i-1;j++)
		   if(i%j==0) {
			   b=false;
			   break;
		   }
	  
		return b;
		
		
	}

}
