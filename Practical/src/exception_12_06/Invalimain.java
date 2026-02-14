package exception_12_06;

public class Invalimain {
	public static void main(String[] args) {
		 
		Input_checker a1=new Input_checker();
		
		try {
			a1.CheckInput("");
		}catch(InvalidInputException e) {
			e.printStackTrace();
			
		}
			
		
	}

}
