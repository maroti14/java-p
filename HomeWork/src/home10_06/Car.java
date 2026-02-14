package home10_06;

import java.util.Scanner;

public class Car extends Vihicle {
	String carname;
	int carmodel;
	double carprice;
	public Car(String vihicle_name, int model, double price, String carname, int carmodel, double carprice) {
		super(vihicle_name, model, price);
		this.carname = carname;
		this.carmodel = carmodel;
		this.carprice = carprice;
	}
	public Car() {
		
	}
	@Override
	void accept_property() {
		super.accept_property();
		Scanner sc= new Scanner(System.in);
		System.out.println("enter carname");
		carname=sc.next();
		System.out.println("enter carmodel");
		carmodel=sc.nextInt();
		System.out.println("car price");
		carprice=sc.nextDouble();
	}
	
	void show() {
		super.show();
		System.out.println("carname"+this.carname);
		System.out.println("car model"+this.carmodel);
		System.out.println("car price"+this.carprice);
	}
}
