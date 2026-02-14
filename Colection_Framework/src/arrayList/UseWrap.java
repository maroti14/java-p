package arrayList;

import java.util.ArrayList;

public class UseWrap {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> a1=new ArrayList<Integer>();
		
		a1.add(12);
		a1.add(55);
		a1.add(66);
		a1.add(33);
//		a1.add("h");  //get error
		
		System.out.println(a1);
	}

}
