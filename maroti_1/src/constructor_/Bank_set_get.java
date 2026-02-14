package constructor_;

public class Bank_set_get {
	public static void main(String[] args) {
		Bank_set a2=new Bank_set();
		
		a2.setAc_no(123456);
		System.out.println(a2.getAc_no());
		
		a2.setBal(8000);
		System.out.println(a2.getBal());
	}

}
