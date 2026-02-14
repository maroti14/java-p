package arraylist1;

import java.util.ArrayList;
import java.util.Iterator;

public class B_Practics {
	
	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		ArrayList b=new ArrayList();
		
		//System.out.println(a.isEmpty());
		a.add(12);
		a.add("Hello");
		a.add(45);
		a.add(62);
		a.add("Java");
		a.add(99);
		a.add("Maroti");
		a.add(94);
		a.add('A');
		a.add("Mango");
		
		b.add("Appale");
		b.add("Banan");
		b.add(85);
		b.add("Chiku");
		b.add(89);
		b.add("kerala");
		b.add(96);
		
		
		
//		System.out.println(a.contains(62));
//		System.out.println(a.containsAll(a));
//		System.out.println(a.get(0));
//		System.out.println(a.getFirst());
//		System.out.println(a.getLast());
//		System.out.println(a.indexOf(45));
//		System.out.println(a.lastIndexOf(a));
//		System.out.println(a.remove(0));
//		System.out.println(a.addAll(b));
//		System.out.println(a);
//		System.out.println();
//		System.out.println(a.retainAll(b));
//		System.out.println(a.size());
//		System.out.println(a.set(0, 14));
//		System.out.println(a);
//		System.out.println(a.reversed());
		
		Iterator a1=a.iterator();
		while(a1.hasNext()) {
			System.out.println(a1.next());
		}
		
	}

}
