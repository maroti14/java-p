package inheritance;

public class Bank_acount {
	double balance;
	double intrestrate;
public Bank_acount() {
		
	}
	public Bank_acount(double balance, double intrestrate) {
		super();
		this.balance = balance;
		this.intrestrate = intrestrate;
	}
	void depo() {
		System.out.println("bank");
		System.out.println("bala"+balance);
		System.out.println("int"+intrestrate);
		
	}

}
