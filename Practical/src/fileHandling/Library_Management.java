package fileHandling;

import java.util.ArrayList;

public class Library_Management {
	
	public static void main(String[] args) {
		
		Library l1=new Library();
		
		ArrayList<Library > l=new ArrayList<Library>();
		
		Book a1=new Book("Good Book", 1, "JBK", 1200, 2024);
		Book a2=new Book("Good bas", 2, "java", 12000, 2025);
		Book a3=new Book("Good not", 3, "Advance", 120, 2026);
		Book a4=new Book("Good bk", 4, "HTML", 100, 2027);
		
		l1.AddBook(a1);
		l1.AddBook(a2);
		l1.AddBook(a3);
		l1.AddBook(a4);
		
		l1.List();
		l1.remove(1);
		System.out.println("==================");
		l1.List();
		l1.saveLibrary();
		System.out.println("===========================");
		l1.LoadLibrary();
		
	}

}
