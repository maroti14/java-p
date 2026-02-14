package constructor_;

public class Bike {
	public static void main(String[] args) {
		Bike_ a1=new Bike_(1000000,140,60);
		Bike_ a2=new Bike_(100000,120,50);
		Bike_ a3=new Bike_(a1,a2);
				}

	
}
