package hashset1;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Key_Value {
	public static void main(String[] args) {
		Map a=new HashMap();
		
		a.put(12000, "maroti");
		a.put("false", "T");
		a.put(12, "maroti");
		a.put("maroti", 120);
		a.put(true, 78);
		a.put(78, 14);
		
//		System.out.println("---"+a.containsKey("T"));
		
		
		Set set=a.keySet();
		Iterator key_va=set.iterator();
		while(key_va.hasNext()){
			System.out.println(key_va.next());
		}
		
		System.out.println();
		Collection map_val=a.values();
		Iterator val=map_val.iterator();
		while(val.hasNext()) {
			System.out.println("valuuse "+val.next());
		}
		
		
	}
}
