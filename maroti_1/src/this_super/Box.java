package this_super;

public class Box {
	double width;
	double hight;
	double dept;
	
	public Box(double width, double hight, double dept) {
		super();
		this.width = width;
		this.hight = hight;
		this.dept = dept;
	}
	
	public Box (double side) {
		this(side,side,side);
		
	}
	
	void show() {
		System.out.println(this.width);
		System.out.println(this.hight);
		System.out.println(this.dept);
	}
	
	double valum () {
		 return width*hight*dept;
	}

}
