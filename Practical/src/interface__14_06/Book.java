package interface__14_06;

public class Book implements LibraryItem {
	
	private String title;
	private int id;
	private String author;
	private boolean borrowed;
	
	public Book(String title,int id,String author,boolean borrowed) {
		this.title=title;
		this.id=id;
		this.author=author;
		this.borrowed=borrowed;
	}
	@Override
	public int Getid() {
		return id;
	}
	@Override
	public boolean isBorrowed() {
		return borrowed;
	}
	@Override
	public void borrowItem() {
		if(isBorrowed()) {
			borrowed=true;
			System.out.println("book has borrewed");
		}
		else {
			System.out.println("book has been alredy borred");
		}
		
	}
	@Override
	public void returnItem() {
		if(isBorrowed()) {
			borrowed=false;
			System.out.println("the book return");
		}else {
			System.out.println("the book is not return");
		}
		
	}
	@Override
	public String getTitle() {
		return title;
	}
	
}
