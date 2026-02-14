package home10_06;

import java.util.Scanner;

public class Vihicle {
	
	String vihicle_name;
	int model;
	double price;
	
	public Vihicle() {
		
	}
	
	public Vihicle(String vihicle_name,int model,double price) {
		this.vihicle_name=vihicle_name;
		this.model=model;
		this.price=price;
	}
	
	void accept_property() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Vihicle name");
		vihicle_name=sc.next();
		System.out.println("enter model");
		model=sc.nextInt();
		System.out.println("enter price");
		price=sc.nextDouble();
	}
	
	void show() {
		
		System.out.println("vihicle name-->"+this.vihicle_name);
		System.out.println("model num-->"+this.model);
		System.out.println("price-->"+this.price);
	}
	
	

}
