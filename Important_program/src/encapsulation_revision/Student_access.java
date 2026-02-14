package encapsulation_revision;

public class Student_access {
	public static void main(String[] args) {
		Student a1= new Student();
		
		 a1.address="pcmc";
		 a1.no=123;
		 
		 a1.setname("maroti");
		 a1.setbal(150000);
		 a1.setphone_num(778885255);
		 a1.setid(12);
		 
		 System.out.println(a1.address);
		 System.out.println(a1.no);
		 
		 System.out.println("name--->"+a1.getname());
		 System.out.println("phone nu--->"+a1.getphone_num());
		 System.out.println("bal-->"+a1.getbal());
		 System.out.println("id--->"+a1.getid());
	 
	}

}
