package arraylist1;

import java.util.ArrayList;
import java.util.Iterator;

public class Main_Student {
	
	public static void main(String[] args) {
		
		ArrayList<Student> s=new  ArrayList<Student>();
		
		Student s1=new  Student(1, "Maroti");
		Student s2=new  Student(1, "kati");
		Student s3=new  Student(1, "buy");
		Student s4=new  Student(4, "tata");
		
		s.add(s1);
		
		System.out.println(s);
		}
		
		
		
	}


