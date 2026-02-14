package com.tka.fli;

import java.io.File;
import java.util.Scanner;

public class Test {
	
	public static void main(String[] args) {
		Flight f1=new Flight(15);
		f1.bookSeat();
		f1.cancelSeat();
		
		
		int a=f1.getSeatsAvailable();
		System.out.println("--------"+a);
//		f1.book();
//		f1.bookCancel();
//		f1.booUpadte();
		
		private int flight=1;
		private String destination;
		private int seatAvailable=15;
		int bookSeat;
		int c;
		int cancel;
		
		public Flight() {
			
		}
		public Flight(int flight, String destination, int seatAvailable) {
			super();
			this.flight = flight;
			this.destination = destination;
			this.seatAvailable = seatAvailable;
		}

		 public void book() {
			 Scanner sc=  new Scanner(System.in);
			 System.out.println("BookSeat");
			 int book=sc.nextInt();
		 bookSeat= seatAvailable-book;
		System.out.println("book - > "+book);
			
		}
		 
		
		
		public void bookCancel() {
			
			Scanner sc  = new Scanner(System.in);
			System.out.println("Cancelseat");
			c=sc.nextInt();
			cancel=seatAvailable-c;
			System.out.println("Cancel - > "+cancel);
			System.out.println();
		}
		
		public void booUpadte() {
			int update = seatAvailable-cancel;
			System.out.println(update);
			System.out.println("Up - >"+seatAvailable);
			
			
		}
		
		public int getFlight() {
			return flight;
		}

		public void setFlight(int flight) {
			this.flight = flight;
		}

		public String getDestination() {
			return destination;
		}

		public void setDestination(String destination) {
			this.destination = destination;
		}

		public int getSeatAvailable() {
			return seatAvailable;
		}

		public void setSeatAvailable(int seatAvailable) {
			this.seatAvailable = seatAvailable;
		}
	}

}
