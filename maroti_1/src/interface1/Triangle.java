package interface1;

public class Triangle implements Shap {
	
	double bredth;
	double lenght;
	
	public Triangle(double bredth,double lenght) {
		
		this.bredth=bredth;
		this.lenght=lenght;
		
	}
	
	@Override
	public double getarea() {
		return lenght*bredth;
		
	}
	

}
