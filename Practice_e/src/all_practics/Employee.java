package all_practics;

import java.util.Scanner;

public class Employee {
	
	private String surname;
	private int sal;
	
	public Employee() {
		
	}
	
	public Employee(String surname,int sal) {
		this.surname=surname;
		this.sal=sal;
	}
	
	public void setSurname(String surname) {
		this.surname=surname;	
	}
	
	public String getSurname() {
		return surname;
	}
	
	public void setSal(int sal) {
		this.sal=sal;
	}
	
	public int getSal() {
		return sal;
	}
	
	void Accept1() {
		Scanner sc=new Scanner(System.in);
		System.out.println(" Enter Surname ");
		surname=sc.next();
		System.out.println(" Enter Salary ");
		sal=sc.nextInt();
	}
	
	void show1() {
		System.out.println("Surname - > "+surname);
		System.out.println("Sal - >"+ sal);
	}

	@Override
	public String toString() {
		return "Employee [surname=" + surname + ", sal=" + sal + "]";
	}
	
	

}
