package method_overriding;

public class Access_shape {
	
	public static void main(String[] args) {
		Shape c1=new Circle(10);
		Shape r1= new Reactangle(12, 12);
		Shape t1=new Trangle(12, 15);
		System.out.println("area circle-->"+c1.calculateArea());
		System.out.println("reactangle-->"+r1.calculateArea());
		System.out.println("trangle-->"+t1.calculateArea());
	}

}
