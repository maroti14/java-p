package interface1;

public class Football implements Playable {
	@Override
	public void play(String name,int player) {
		System.out.println("name-->"+name);
		System.out.println("noOfPlayer-->"+player);
	}

}
