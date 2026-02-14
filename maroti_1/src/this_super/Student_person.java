package this_super;

public class Student_person extends Person {
	int Stu_id;
	public Student_person() {
		
	}

	public Student_person(String name, int age, int stu_id ) {
		super(name, age);
		this.Stu_id = stu_id;
		
	}
	void getinfo() {
		super.getinfo();
		System.out.println(this.Stu_id);
	}
}
