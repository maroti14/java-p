package fileHandling;

import java.io.Serializable;

public class Book implements Serializable {
	
	private String Title;
	private int ISBN;
	private String AuthorName;
	private double LibFees;
	private int year;
	
	public Book() {
		
	}
	public Book(String Title,int ISBN,String AuthorName,double LibFees,int year ) {
		this.Title=Title;
		this.ISBN=ISBN;
		this.AuthorName=AuthorName;
		this.LibFees=LibFees;
		this.year=year;
	}
	public String getTitle() {
		return Title;
	}
	public void setTitle(String title) {
		Title = title;
	}
	public int getISBN() {
		return ISBN;
	}
	public void setISBN(int iSBN) {
		ISBN = iSBN;
	}
	public String getAuthorName() {
		return AuthorName;
	}
	public void setAuthorName(String authorName) {
		AuthorName = authorName;
	}
	public double getLibFees() {
		return LibFees;
	}
	public void setLibFees(double libFees) {
		LibFees = libFees;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	@Override
	public String toString() {
		return "Book [Title=" + Title + ", ISBN=" + ISBN + ", AuthorName=" + AuthorName + ", LibFees=" + LibFees
				+ ", year=" + year + "]";
	}
	
	
	
	
}
