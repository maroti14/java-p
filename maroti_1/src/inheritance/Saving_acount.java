package inheritance;

public class Saving_acount extends Bank_acount {
	int  minimum_b;
	public Saving_acount(double balance, double intrestrate, int minimum_b) {
		super(balance, intrestrate);
		this.minimum_b = minimum_b;
	}
	void windrow() {
		System.out.println("saving");
		System.out.println("balance"+balance);
		System.out.println("intrest"+intrestrate);
		System.out.println("minimum"+minimum_b);
	}

	
	
}
