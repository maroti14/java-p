package interface1;

public class Access_flyable {
	
	public static void main(String[] args) {
		
		Flyable s1=new Sapacecreaft();
		s1.fly_obje();
		
		Flyable h1=new Helicopter();
		h1.fly_obje();
		
		Flyable a1=new Aeroplane();
		a1.fly_obje();
	}

}
