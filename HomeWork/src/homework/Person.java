package homework;

public class Person {
	private String name;
	private double amount;
	public Person() {
	}
	public Person(String name, int amount)  {
		this.amount=amount;
		this.name=name;
	}
	 public void  setname(String name) {
		 this.name=name;
	 }
	 public String getname() {
		 return name;
		 
	 }
	 
	 public void setamount(int amount) {
		 this.amount=amount;
	 }
	 
	 public double getamount() {
		 return amount;
	 }
	@Override
	public String toString() {
		return "Person [name=>" + name + ", amount=>" + amount + "]";
	}
      
	
	 
    }
	
	
	
