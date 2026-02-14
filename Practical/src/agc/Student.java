package agc;

class s {
	
	  s() {
		System.out.println("Start");
	}
	
	void Add() {
		System.out.println("Hello Add Method");
	}
	@Override
	public void finalize() {
		System.out.println("Finalize() for - > "+this);
	}
	
	public class Student{
	
	public static void main(String[] args) {
		s a1 = new s();
		a1.Add();
		a1=null;
		System.runFinalization();
		System.gc();
		System.out.println("ddddddd");
	}
	}
}






