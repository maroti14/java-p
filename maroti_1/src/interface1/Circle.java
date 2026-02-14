package interface1;

public class Circle implements Shap {
	
	double radius;
	public Circle(double radius) {
		this.radius=radius;
	}
	
	public double getarea() {
		return 3.14*radius;
	}

}
