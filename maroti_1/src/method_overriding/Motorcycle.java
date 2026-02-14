package method_overriding;

public class Motorcycle extends Vihicle {
	@Override
	void startEngine() {
		System.out.println("star motor");
	}
	@Override
	void stopEngin() {
		System.out.println("stop motor");
	}
	

}
