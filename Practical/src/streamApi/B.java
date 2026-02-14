package streamApi;

import java.util.ArrayList;

public class B {
	
	public static void main(String[] args) {
		ArrayList<Integer> a=new ArrayList<Integer>();
		
		a.add(128);
		a.add(2);
		a.add(55);
		a.add(7);
		a.add(6);
		a.add(56);
		a.add(88);
		a.add(79);
		a.add(85);
		a.add(12);
		a.add(55);
		
//		a.stream().forEach(s->System.out.println(s));
//		a.stream().sorted().forEach(s->System.out.println(s));
//		a.stream().mapToInt(s->s+s).forEach(s->System.out.println(s));
//		int b=a.stream().mapToInt(s->s).max().getAsInt();
//		System.out.println(b);
		
//		int b=a.stream().mapToInt(s->s).min().getAsInt();
//		System.out.println(b);
		
//		int b=a.stream().mapToInt(s->s+s).sum();
//		System.out.println(b);
		
//		double b=a.stream().mapToInt(s->s).average().getAsDouble();
//		System.out.println(b);
		
//		a.stream().sorted((a1,a2)->a1-a2).forEach(s->System.out.println(s));
		a.stream().filter(d->d%2==0).forEach(s->System.out.println(s));
	}

}
