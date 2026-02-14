package method_overriding;

public class Circle extends Shape {
	double radius,pi=3.14;
	
	public Circle(double radius) {
		this.radius=radius;
	}
	
	double calculateArea() {
		return pi*radius*radius;
	}

}
