package map_1;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Practics {
	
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
		
		Set set= a.entrySet();
		
		Iterator entryitr = set.iterator();
		while(entryitr.hasNext()) {
			Object o = entryitr.next();
			Map.Entry entry = (Map.Entry) (o);
			
			System.out.println("Ket - > "+entry.getKey()+"  value - > "+entry.getValue());
		}
		
		
	}

}
