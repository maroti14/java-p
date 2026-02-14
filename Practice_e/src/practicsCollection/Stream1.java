package practicsCollection;

import java.util.ArrayList;

public class Stream1 {
	
	public static void main(String[] args) {
		ArrayList<Integer> a = new ArrayList<Integer>();
		a.add(12);
		a.add(52);
		a.add(85);
		a.add(85);
		a.add(45);
		a.add(2);
		a.add(8);
		
//		a.stream().mapToInt(s->s+s).forEach(b->System.out.println(b));
//		a.stream().sorted().forEach(s->System.out.println(s));
//		int v=a.stream().mapToInt(b->b).min().getAsInt();
//		System.out.println(v);.
//		int b = a.stream().mapToInt(s->s).max().getAsInt();
//		System.out.println(b);
//		int b= a.stream().mapToInt(s->s).sum();
//		System.out.println(b);
//		double aa= a.stream().mapToInt(w->w).average().getAsDouble();
//		System.out.println(aa);
		
//		a.stream().filter(s->s%2==0).forEach(w->System.out.println(w));

	}

}



//System.out.println(a.contains(12));
//System.out.println(a.indexOf(45));
//System.out.println(a.isEmpty());
//System.out.println(a.lastIndexOf(2));
//System.out.println(a.remove(0));
//System.out.println(a.size());
//System.out.println(a.get(1));
//System.out.println(a.getFirst());
//System.out.println(a.reversed());
//a.add(1, 36);
//System.out.println(a);
//System.out.println(a.set(0, 45));
