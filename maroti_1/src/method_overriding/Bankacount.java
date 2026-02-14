package method_overriding;

public class Bankacount {
	int acount_num;
	double balance;
	
	public Bankacount(int acount_num,double balance) {
		this.acount_num=acount_num;
		this.balance=balance;
	}
	
	void depposite(double amount) {
		balance=balance+amount;
		//System.out.println("doposite add "+balance);
		
	}
	
	void windraw(double amount) {
		balance=balance-amount;
		//System.out.println("windraw "+balance);
	}
	
	double getbalance() {
		
		return balance;
		
	}

}
