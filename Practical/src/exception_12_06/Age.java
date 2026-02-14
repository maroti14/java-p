package exception_12_06;

public class Age extends Exception {
	
	private String msg;
	
	public Age(String msg) {
		this.msg=msg;
	}
	
	void show() {
		System.out.println(msg);
	}
	

}
