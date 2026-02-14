package interface1;

public class Basketball implements Playable {
	
	@Override
	public void play(String name,int player) {
		System.out.println("basketball name--> "+name);
		System.out.println("basket player-->"+player);
	}

}
