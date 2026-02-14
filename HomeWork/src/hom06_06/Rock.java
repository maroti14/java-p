package hom06_06;

public class Rock extends Block {
	String name;
	public Rock() {
		
	}
	public Rock(String collage, String name) {
		super(collage);
		this.name = name;
	}
	@Override
	public String toString() {
		return "Rock [name=" + name + ", toString()=" + super.toString() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + "]";
	}
	
	
	

}
