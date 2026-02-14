package filehandling;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Student {
	
	private String name;
	private int age;
	private File file;
	private FileWriter writer;
	private BufferedWriter my_writer;
	public Student() {
		
	}
	
	public Student(String name,int age) {
		this.name=name;
		this.age=age;
		Write_Data();
	}
	
	void Show_Data() {
		System.out.println("Name - - > "+name+", Age - - > "+age);
	}
	
	public void Write_Data() {
		file=new File("D:\\MTT\\Student.txt");
		try {
			writer=new FileWriter(file);
			my_writer=new BufferedWriter(writer);
			//my_writer=new BufferedWriter(new FileWriter("D:\\MTT\\Student.txt"));
			my_writer.write(name);
			my_writer.write("---");
			my_writer.write(age);
			my_writer.newLine();
			my_writer.flush();
			my_writer.close();
			System.out.println("Data Write ...");
		}catch(IOException e) {
			System.out.println(e);
		}
		
	}

}
