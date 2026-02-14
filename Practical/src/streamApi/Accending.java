package streamApi;

import java.util.ArrayList;

public class Accending {
	
	public static void main(String[] args) {
		ArrayList<Integer> a=new ArrayList<Integer>();
		
		a.add(120);
		a.add(45);
		a.add(55);
		a.add(7);
		a.add(6);
		a.add(56);
		a.add(88);
		a.add(79);
		a.add(85);
	    a.add(12);
		a.add(55);
		
//		a.stream().mapToInt(s->s+s).forEach(b->System.out.println(b));
//		a.stream().sorted().forEach(b->System.out.println(b));
//		int c=a.stream().mapToInt(b->b).min().getAsInt();
//		System.out.println(c);
//		int d=a.stream().mapToInt(b->b).max().getAsInt();
//		System.out.println(d);
		
//		int w=a.stream().mapToInt(b->b).sum();
//		System.out.println(w);
//		
//		double b=a.stream().mapToInt(x->x).average().getAsDouble();
//		System.out.println(b);
		
		a.stream().sorted((i1,i2)->i1-i2).forEach(b->System.out.println(b));
//		a.stream().filter(d->d%2==0).forEach(s->System.out.println(s));
//		a.stream().mapToInt(s->s*s).forEach(d->System.out.println(d));
	}

}
