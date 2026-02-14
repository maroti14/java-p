package interface1;

public class Reactangle implements Shap {
	double base;
	double height;
	public Reactangle(double base,double height) {
		this.base=base;
		this.height=height;
	}
	
	@Override
	public double getarea() {
		return base*height;
		
	}
	
}
