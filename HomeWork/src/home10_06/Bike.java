package home10_06;

import java.util.Scanner;

public class Bike extends Vihicle {
	String Bikename;
	String bikecolor;
	double bike_price;
	
	public Bike(String vihicle_name, int model, double price, String bikename, String bikecolor, double bike_price) {
		super(vihicle_name, model, price);
		this.Bikename = bikename;
		this.bikecolor = bikecolor;
		this.bike_price = bike_price;
	}
	public Bike() {
		
	}
	
	void accept_property() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter bike name");
		Bikename=sc.next();
		System.out.println("bike color");
		bikecolor=sc.next();
		System.out.println("enter bike price");
		bike_price=sc.nextDouble();
	}
	
	void show() {
		System.out.println("bike name-->"+this.Bikename);
		System.out.println("bike color--->"+this.bikecolor);
		System.out.println("bike price--->"+this.bike_price);
	}
	

}
