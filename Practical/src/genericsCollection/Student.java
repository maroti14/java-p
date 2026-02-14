package genericsCollection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Student {
	
	private String name;
	private int roll_num;
	private int mark;
	
	public Student() {
		
	}
	
	public Student(String name,int roll_num,int mark) {
		this.name=name;
		this.roll_num=roll_num;
		this.mark=mark;
		
	}
	
	ArrayList<Student> aa=new ArrayList<Student>();
	
	public void Accept_Value() {
		Scanner sc=new Scanner(System.in);
		int k=0;
		while(k<5){
			System.out.println("enter name");
			name =sc.next();
			System.out.println("enter roll");
			roll_num=sc.nextInt();
			System.out.println("mark");
			mark=sc.nextInt();
		aa.add(new Student(name, roll_num, mark) );
			k++;
		}
		
		Iterator<Student> itr= aa.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", roll_num=" + roll_num + ", mark=" + mark + ", aa=" + aa + "]";
	}
	
	}

