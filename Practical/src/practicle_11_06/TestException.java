package practicle_11_06;

public class TestException {
	
	void ValidAge(int age)throws InvalidAgeException{
		if(age<18) {
			System.out.println("not vote");
		}else {
			System.out.println("you can do vote");
		}
	}

}
