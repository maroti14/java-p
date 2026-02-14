package constructor_;

public class Bike_ {
	private double price;
	private int speed;
	private int ave;
	
	public Bike_(double p,int s,int a) {
		price=p;
		speed=s;
		ave=a;
	}
	
	public Bike_(Bike_ a1,Bike_ a2) {
		
		if(a1.price>=a2.price) {
			System.out.println("a1 is a expensive bike");
		}
		else if(a2.price>a1.price) {
			System.out.println("b is expensive");
			
		}
	}
	

}
