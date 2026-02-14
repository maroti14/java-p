package hashset1;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSet_ {
	
	public static void main(String[] args) {
		 
		int a[]= {4,9,8,5,22,3,6,849,6,55,8,8,9,2,2};
		
		TreeSet<Integer> so=new  TreeSet<Integer>();
		
		for(int i=0;i<a.length;i++) {
			so.add(a[i]);
		}
		System.out.println(so);
	}

}
