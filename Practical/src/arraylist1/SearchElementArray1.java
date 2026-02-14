package arraylist1;

import java.util.ArrayList;

public class SearchElementArray1 {
	
	ArrayList a=new ArrayList();
	
	public void SearchElement() {
		a.add(12);
		a.add("maroti");
		a.add("mango");
		a.add(12.2);
		a.add(false);
		a.add(14);
		
		System.out.println(a.contains("kk"));
	}
	public static void main(String[] args) {
		SearchElementArray1 s1=new SearchElementArray1();
		s1.SearchElement();
	}

}
