package interface__14_06;

public class Access_LibraryItem {
	
	public static void main(String[] args) {
		
		LibraryItem b1=new Book("one man", 101,"ramesh kaka", true);
		
		
		b1.borrowItem();
		b1.returnItem();
		b1.borrowItem();
		b1.returnItem();
	}

}
