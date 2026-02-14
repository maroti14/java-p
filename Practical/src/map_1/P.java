package map_1;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class P {
	
	public static void main(String[] args) {
		
Map a=new HashMap();
		
		a.put(1, "hello");
		a.put(2, "java");
		a.put("false", "bool");
		a.put("com", "facile");
		a.put(3, "java");
		a.put(4, "A");
		a.put(5, "how");
		a.put("JBK", "python");
		
		Set set= a.keySet(); 
		Iterator val_itr= set.iterator();
		while(val_itr.hasNext()) {
			Object o = val_itr.next();
			System.out.println(o);
		}
		System.out.println();
		 Collection c = a.values();
		 Iterator itr= c.iterator();
		 while(itr.hasNext()) {
			 Object o = itr.next();
			 System.out.println(o);
		 }
		
	}

}
