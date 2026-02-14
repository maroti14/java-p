package interface1;

public class Access_Playable {
	
	public static void main(String[] args) {
		
		Playable f1=new Football();
		f1.play("maroti", 2);
		
		Playable v1=new Vollball();
		v1.play("rono", 7);
		
		Playable p1= new Basketball();
		p1.play("virat", 11);
	}

}
