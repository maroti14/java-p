package a;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Student {
	
	private String name;
	private int age;
	private File file;
	private FileWriter filew;
	private BufferedWriter bw;
	
	public Student() {
		
	}
	
	public Student(String name,int age) {
		this.name=name;
		this.age=age;
		Writ_Data();
	}
	
	public void Show() {
		System.out.println("Name --> "+name+"  age-->"+age);
	}
	
	public void Writ_Data() {
		file= new File("D:\\crushed\\st.txt");
		try {
			filew = new FileWriter(file);
			bw = new BufferedWriter(filew);
			bw.write(name);
			bw.write(age);
			bw.newLine();
			bw.flush();
			bw.close();
			System.out.println("done Write");
		}catch(IOException e) {
			System.out.println(e);
		}
	}

}
