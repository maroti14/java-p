package method_overloading;

public class AccessCalculatore {
	public static void main(String[] args) {
		Calculator a2= new Calculator();
		
		a2.add(12, 12);
		a2.add(45.6, 50.8);
		a2.add("maroti", "talware");
	}

}
