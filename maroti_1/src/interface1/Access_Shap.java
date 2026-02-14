package interface1;

public class Access_Shap {
	public static void main(String[] args) {
		
		
		
		Shap t1=new Triangle(12, 12);
		
		Shap r1=new Reactangle(12, 15);
		
		Shap c1=new Circle(12);
		
		System.out.println(r1.getarea());		
	}

}
