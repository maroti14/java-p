package feature_1_8;

public class LamdaMain {
	
	public static void main(String[] args) {
		Lamda a1=(a,b) ->  a+b;
		int y=a1.Add(120,10);
		System.out.println(y);
		
		Lamda2 a2= ()-> System.out.println("Hello Lamda");
		
		a2.Add1();
	}
	

}
