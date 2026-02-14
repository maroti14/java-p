package home_19_06;

import java.util.Scanner;

public class Book {
	
	String book_name;
	int price;
	String Author;
	
	public void accept(Book b[]) {
		Scanner sc=new Scanner(System.in);
		int i=0;
		while(i<b.length) {
			b[i]=new Book();
			System.out.println("enter book name");
			b[i].book_name=sc.next();
			System.out.println("enter book price");
			b[i].price=sc.nextInt();
			System.out.println("enter autor name");
			b[i].Author=sc.next();
			i++;
			
		}
	}
	
	public void show(Book b[]) {
		int j=0;
		while(j<b.length) {
			
			System.out.println("Bookname-->"+b[j].book_name);
			System.out.println("book price-->"+b[j].price);
			System.out.println("book Author-->"+b[j].Author);
			j++;
			
		}
	}
	

}
