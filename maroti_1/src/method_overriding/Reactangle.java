package method_overriding;

public class Reactangle extends Shape {
	
	double lenght,bredth;
	
	public Reactangle(double length,double bredth) {
		this.lenght=length;
		this.bredth=bredth;
	}
	
	double calculateArea() {
		return lenght*bredth;
	}
	
	

}
