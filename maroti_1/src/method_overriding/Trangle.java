package method_overriding;

public class Trangle extends Shape {
	double base,height ;
	
	public Trangle(double base,double height) {
		this.base=base;
		this.height=height;
	}
	
	double calculateArea() {
		return 0.5*base*height;
	}

}
