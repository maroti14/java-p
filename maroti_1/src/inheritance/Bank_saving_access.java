package inheritance;

public class Bank_saving_access {
	public static void main(String[] args) {
		Bank_acount a1=new Bank_acount(10000,12);
		a1.depo();
		Saving_acount a2=new Saving_acount(10000, 12, 15000);
		a2.windrow();
		
	}

}
