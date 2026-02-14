package hashset1;

import java.util.HashSet;

public class HashSetDuplicate {
	
	public static void main(String[] args) {
		int aar[]= {12,5,6,8,4,1,52,4,4,5,5,5,};
		
		HashSet<Integer> a=new HashSet<Integer>();
		
		for(int i=0;i<aar.length;i++) {
		
		a.add(aar[i]);                            //duplicate not allowed
		
		}
		
		System.out.println(a);
	}

}
