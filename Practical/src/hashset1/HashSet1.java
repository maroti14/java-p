package hashset1;

import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;

public class HashSet1 {
	
	HashSet s=new HashSet();
	
	public   void addValue() {
		s.add(12);
		s.add(10);
		s.add(78);
		s.add(45);
		s.add(12);
		System.out.println(s);
		Iterator a=s.iterator();
		
		while(a.hasNext()) {
			System.out.println(a.next());
		}
		for(Object ss: s) {
			System.out.println("for each ---->"+ss);
		}
		
	}
	
	void Empty() {
HashSet a=new HashSet();
		
		a.add(120);
		a.add(150);
		a.add(12);
		a.add(78);
		a.add(14);
		a.add(96);
		System.out.println(a.removeAll(a));
//		System.out.println(a.isEmpty());
		System.out.println(a);
	}
	
	void Clone() {
HashSet a=new HashSet();
HashSet b=new HashSet();
		a.add(120);
		a.add(150);
		a.add(12);
		a.add(78);
		a.add(14);
		a.add(96);
		
	  b=   (HashSet) a.clone();
	  System.out.println("a-->"+a);
	  System.out.println();
	  System.out.println("b-->"+b);
	}
	
	void Convert() {
		HashSet a=new HashSet();
		a.add(120);
		a.add(150);
		a.add(12);
		a.add(78);
		a.add(14);
		a.add(96);
		
	Object[] b	=a.toArray();
	System.out.println(b);
	}
	
	void Convert1() {
		HashSet a=new HashSet();
		a.add(120);
		a.add(150);
		a.add(12);
		a.add(78);
		a.add(14);
		a.add(96);
		
		TreeSet b= new TreeSet(a);
		Iterator aa=b.iterator();
		while(aa.hasNext()) {
			System.out.println(aa.next());
		}
		
		
		
	}
	
	public static void main(String[] args) {
		HashSet1 a1=new HashSet1();
//		a1.addValue();
//		a1.Empty();
//		a1.Clone();
		a1.Convert();
	}

}
