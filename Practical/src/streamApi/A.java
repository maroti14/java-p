package streamApi;

import java.util.ArrayList;

public class A {
	
	public static void main(String[] args) {
		ArrayList<Integer> a1=new ArrayList <Integer> ();
		a1.add(12);
		a1.add(45);
		a1.add(5);
		a1.add(88);
		a1.add(66);
		a1.add(55);
		a1.add(8);
		
//		a1.stream().forEach(a->System.out.println(a));
//		a1.stream().sorted().forEach(a->System.out.println(a));
//		a1.stream().sorted((i1,i2)->i2 -i1).forEach(d->System.out.println(d));
//		a1.stream().mapToInt(e->e*e).forEach(v->System.out.println(v));
//		a1.stream().filter(b->b%2==0).mapToInt(p->p).forEach(d->System.out.println(d));
		int aaa=a1.stream().mapToInt(x->x+x).sum();
		System.out.println("Sum==> "+aaa);
	}

}
