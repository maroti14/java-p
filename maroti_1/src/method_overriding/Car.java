package method_overriding;

public class Car extends Vihicle {
	@Override
	void startEngine(){
		System.out.println("car Start");
	}
	@Override
	void stopEngin() {
		System.out.println("stop car");
	}
	
	

}
