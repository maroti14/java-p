package interface1;

public class Vollball implements Playable {
	
	@Override
	public void play(String name,int player) {
		System.out.println("volayy name--> "+name);
		System.out.println("volly  playe-->"+player);
	}

}
