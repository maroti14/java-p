package abstraction_revision;

public class Student extends Collage {
	void info(int id,String name) {
		System.out.println("id-->"+id);
		System.out.println("name-->"+name);
	}
	
	public void  add(String namef,String city,int id) {
		System.out.println("namf-->"+namef);
		System.out.println("city-->"+city);
		System.out.println("id---->"+id);
		super.mainn();
	}
	
	
	
}
