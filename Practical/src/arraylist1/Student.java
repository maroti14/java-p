package arraylist1;

public class Student {
	
	private int id;
	private String name;
	
	public Student(int id ,String name) {
		this.id=id;
		this.name=name;
	}
	
	public void setId(int id){
		this.id=id;
	}
	
	public int getId() {
		return id;
	}
	
	public void setName() {
		this.name=name;
	}
	@Override
	public String toString() {
		return "[id =  "+ id +" name "+name+"]";
	}


	

}
