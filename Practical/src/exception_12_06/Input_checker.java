package exception_12_06;

public class Input_checker {
	
	void CheckInput(String i)throws InvalidInputException{
		if(i==null || i.isEmpty()) {
			throw new InvalidInputException("string should not be empty or null");
		}else {
			System.out.println("input string is "+i);
		}
	}

}
