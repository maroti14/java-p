package practics;

public class CheckEvenDigit {
	
	public static void main(String[] args) {
		int [] nums ={12,345,22,6,7898};
      System.out.println(findNumber(nums));
//      System.out.println(digit(12345));
  
	}
	
	
//	static int findNumber(int num[]) {
//		int count = 0;
//		for(int i=0;i<num.length;i++) {
//			if(evenCheck(i)) {
//				count++;
//			}
//		}
//		return count ;
//	}
	 static int findNumber(int[]nums){
	        int count =0;
	        for (int num:nums){
	          if(evenCheck(num)){
	              count++;
	          }
	        }
	        return  count;
	    }
	
	static boolean evenCheck(int num) {
		int number = digitCount(num);
		if(number%2==0) {
			return true;
		}
		return false;
		
	}
	
	static int digitCount(int num) {
//		if(num<0) {
//			num=num*1;
//		}
		
		int count =0;
		while(num>0) {
			count++;
			num=num/10;
		}
		return count;
	}

}
