package interface__14_06;

public class Dvd implements LibraryItem {
	
	private String title;
	private int id;
	private String author;
	private boolean borrowed;
	
	public Dvd(String title,int id,String author,boolean borrowed) {
		this.title=title;
		this.id=id;
		this.author=author;
		this.borrowed=borrowed;
	}
	
	public String getTitle() {
		return title;
	}
	
	public int getid() {
		return id;
	}
	
	public boolean isBorrowed() {
		return borrowed;
	}
	
	public void borrowItem() {
		if(isBorrowed()) {
			borrowed=true;
			System.out.println("book has borrowed");
		}else {
			
		}
	}


	
}
