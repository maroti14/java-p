package exception_12_06;

public class Nullpointer_Exx {
	
	public static void main(String[] args) {
		String a=null;
		
		try {
		
			int  b = a.length();
			System.out.println(b);
			
		}catch(NullPointerException e) {
			System.out.println(e);
		}
	}

}
