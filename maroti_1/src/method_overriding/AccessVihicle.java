package method_overriding;

public class AccessVihicle {
	public static void main(String[] args) {
		Vihicle m1=new Motorcycle();
		m1.startEngine();
		m1.stopEngin();
		
		Vihicle c1=new Car();
		c1.startEngine();
		c1.stopEngin();
	}

}
