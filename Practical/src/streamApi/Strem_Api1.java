package streamApi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collector;

public class Strem_Api1 {
	
	public static void main(String[] args) {
		List<Integer> a=new ArrayList<Integer>();
		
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
		
		//list.stream().forEach(s-> System.out.println(s));
//		list.stream().sorted().forEach(s->System.out.println(s));
//		list.stream().sorted((i1,i2)->i1 -i2).forEach(r->System.out.println(r));
//		list.stream().mapToInt(e->e*e).forEach(s->System.out.println(s));
		
//		int sum = list.stream().filter(d->d%2==0).mapToInt(n->n).sum();
//		System.out.println("sum----> "+sum);
		
//		double avg=list.stream().mapToInt(p->p).average().getAsDouble();
//		System.out.println(avg);
		
//		list.stream().distinct().forEach(s->System.out.println(s));
	
	}

}
