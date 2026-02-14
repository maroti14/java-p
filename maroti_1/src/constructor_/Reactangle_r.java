package constructor_;

public class Reactangle_r {
	int length;
	int breadth;
//	int area;
	
	public Reactangle_r(int a) {
//		length=a;
//		breadth=b;
////		area=c
		this(a,a);
	}
	public Reactangle_r(int l,int b) {
		length=l;
		breadth=b;
	
		
	}
	public int par() {
		return 2*(length+breadth);
	}

}
