package string;

public class InBuild_String {
	
	public static void main(String[] args) {
		String s1="i love java programing";
		
		System.out.println(s1.length());
		System.out.println(s1.toUpperCase());
		System.out.println(s1.toLowerCase());
		System.out.println(s1.startsWith("i"));
		System.out.println(s1.endsWith("ing"));
		System.out.println(s1.indexOf('a'));
		int index=s1.indexOf('a', 9);
		System.out.println(index);
		System.out.println();
		System.out.println(s1.indexOf("java"));
		System.out.println();
		String st=s1.replace("java", "maroti");
		System.out.println(st);
//		System.out.println(s1.replace("i", "don like"));
		System.out.println(s1.replace('a', 'm'));
		System.out.println();
		
//		String name="maroti";
//		String surname="talware "+name;
//		System.out.println(surname);
		
		System.out.println(s1.substring(3));
		System.out.println(s1.substring(0, 10));
		System.out.println(s1.subSequence(0, 15));
		
		
	}
}
		