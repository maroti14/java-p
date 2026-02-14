package home13_06;

//import java.util.Scanner;

public class Box {
	
	double length;
	double breadth;
	double height;
	double valume;
	public Box() {
		
	}
	public  Box(double length,double breadth,double height) {
		this.length=length;
		this.breadth=breadth;
		this.height=height;
	}
	
	double val() {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter length");
//		length=sc.nextDouble();
//		System.out.println("Enter breadth");
//		breadth=sc.nextDouble();
//		System.out.println("Enter height");
//		height=sc.nextDouble();
		
		valume= length*breadth*height;
		return valume;
	}
}
