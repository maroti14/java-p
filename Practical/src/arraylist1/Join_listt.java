package arraylist1;

import java.util.ArrayList;

public class Join_listt {
	
	ArrayList a=new ArrayList();
	ArrayList b=new ArrayList();
	
	
	
	void add() {
		
		a.add(120);
		a.add("hekk");
		a.add("java");
		a.add(12.2);
		a.add("mango");
		a.add(120);
		
		b.add("apple");
		b.add("kar");
		b.add("chiku");
		b.add("class");
		b.add(10.1);
		b.add(false);
		System.out.println();
		a.addAll(b);
		a.removeAll(b);
//		a.retainAll(b);
		System.out.println(a);
//		System.out.println(a.size());
	}
	public static void main(String[] args) {
		Join_listt j1=new Join_listt();
		j1.add();
	}

}
