package method_overriding;

public class Accessbankacount {
	public static void main(String[] args) {
		Bankacount a1=new Bankacount(1234, 15000);
		a1.depposite(10000);
		System.out.println("amount after diposite "+a1.getbalance());
		a1.windraw(5000);
		System.out.println("amount windrow"+a1.getbalance());
		
		System.out.println();
		Savingacount s1=new Savingacount(1233, 10000);
//		s1.windraw(1000);
	}

}
