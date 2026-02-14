package agc;

import agc.s.Student;

public class StudentDemo {
	
	public static void main(String[] args) {
		Student a1 = new Student();
		a1.Add();
		a1=null;
//		a1.cleanUp();
//		System.runFinalization();
		System.gc();
//		System.out.println("ddddddd");
	}

}
