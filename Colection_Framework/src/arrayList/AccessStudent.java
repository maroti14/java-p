package arrayList;

import java.util.ArrayList;

public class AccessStudent {
	public static void main(String[] args) {
		ArrayList<Student1> a1=new ArrayList<Student1>();
		
//		Student1 s1=new Student1(1, "maroti");
//		Student1 s2=new Student1(2, "kadya");
//		Student1 s3=new Student1(3, "rohan");
		
		a1.add(new Student1(12000, ",mm"));
		
//		a1.add(s1);
//		a1.add(s2);
//		a1.add(s3);
		System.out.println(a1);
		
		
	}

}
