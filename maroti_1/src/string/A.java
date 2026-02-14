package string;

public class A {

//	-: String ss="abcbbayrtryay";
//	-: output -> "abcbyartryay";
	
	/*public static void main(String[] args) {
		String n="abcbbayrtryay";
	    StringBuilder sb = new StringBuilder();
	    for(char c : n.toCharArray() ) {
	    	if(sb.indexOf(String.valueOf(c)) == -1 ) {
	    		sb.append(c);
	    	}
	    }
	    System.out.println(sb.toString());
		
	} */
	
//	public static void main(String[] args) {
//        String ss = "abcbbayrtryay";
//        // Replace the first occurrence of "bb" with "b"
//        String result = ss.replaceFirst("bb", "b");
//        System.out.println(result); // Output: "abcbyartryay"
//    }
	
	public static void main(String[] args) {
		String n="ramaniraman";
		
		StringBuilder s1=new StringBuilder(n);
		StringBuffer s2=new StringBuffer(n);
		
		s2.reverse();
//		System.out.println(s2);
//		s1.reverse();
//		System.out.println(s1);
		s1.substring(5);
		System.out.println(s1);
	}
	

}
