package hashset1;

import java.util.HashMap;
import java.util.Map;

public class Hash_map1 {
	
	public static void main(String[] args) {
		Map a=new HashMap ();
		
		a.put(12000, "maroti");
		a.put("false", "T");
		a.put(12, "maroti");
		a.put("maroti", 120);
		a.put(true, 78);
		a.put(78, 14);
//		System.out.println(a);
//		a.clear();
//		System.out.println(a);
		
		System.out.println(a.isEmpty());
//		System.out.println(a.remove("false", "T"));
		System.out.println(a.size());
//		System.out.println(a.);
		
	}

}
