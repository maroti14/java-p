package homework;

public class TestAnimal {
	
	public static void main(String[] args) {
		
//		Object aa= new Animal();
//		System.out.println(aa);
		
		Animal a1=new Dog();
		a1.mySound();
		a1.myfoodType();
		
		Animal a2=new Tiger();
		a2.mySound();
		a2.myfoodType();
		
	}

}
