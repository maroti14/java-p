package method_overriding;

public class Savingacount extends Bankacount{
	int min_balance=100;
	@Override
	void windraw(double amount) {
		
	
		if(balance>100) {
			super.windraw(amount);
		}
		
		else {
			System.out.println("not windraw");
		}
		
	}

	public Savingacount(int acount_num, double balance) {
		super(acount_num, balance);
	}
	
	

}
