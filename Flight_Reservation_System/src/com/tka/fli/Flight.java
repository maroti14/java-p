package com.tka.fli;

import java.util.Scanner;

public class Flight {
	
	private int totalseat=15;
	Scanner sc = new Scanner(System.in);
	
	
	public Flight() {
		
	}
	public Flight(int totalseat) {
		super();
		this.totalseat = totalseat;
	}

	public int getTotalseat() {
		return totalseat;
	}

	public void setTotalseat(int totalseat) {
		this.totalseat = totalseat;
	}
	
	
	public int bookSeat() {
		
//		System.out.println("Book Seat "+totalseat+" sets are avaliable");
		System.out.println("Book seat");
		int bookseat = sc.nextInt();
		while(bookseat>totalseat) {
			if(bookseat>totalseat) {
				return 0;
		}else {
			totalseat=totalseat-bookseat;
		}	
	}
		return bookseat;
	}
	
	public void cancleseat() {
//		System.out.println("cancle seats");
		int cancle = sc.nextInt();
		totalseat = cancle + totalseat;
		System.out.println("successfully cancled seat "+ cancle+" avaliable seats are "+totalseat);
	}
	
	public void avaliable() {
		System.out.println(totalseat + " seats are avaliable");
	}
	
	public static void main(String[] args) {
		Flight f = new Flight();
		System.out.println("successfully booked seat "+f.bookSeat() +" avaliable seats are "+f.totalseat);

//		System.out.println("cancle seats");
//		f.cancleseat();
//		f.avaliable();
	}
	
}