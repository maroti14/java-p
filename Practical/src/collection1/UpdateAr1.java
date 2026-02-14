package collection1;

import java.util.ArrayList;

public class UpdateAr1 {
	
	ArrayList a=new ArrayList();
	
	void update() {
		a.add(11);
		a.add(100);
		a.add("mango");
		a.add(12.9);
		a.add(false);
		a.add("apple");
		a.add('A');
		a.add("chiiku");
		a.set(1, "maroti");
		System.out.println(a);

		for(int i=0;i<a.size();i++) {
			System.out.println(a.get(i));
		}
		
		
	}
	public static void main(String[] args) {
		UpdateAr1 a1=new UpdateAr1();
		a1.update(); 
	}

}
