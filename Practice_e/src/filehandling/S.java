package filehandling;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class S {
	
	String name;
	int age;
	
	private File file;
	private FileWriter fileWri;
	private BufferedWriter Bufferwri;
	
	public S() {
		
	}
	
	public S(String name , int age) {
		this.name=name;
		this.age=age;
		DataWrite();
	}
	
	public void DataWrite() {
		try {
			
			file=new File("D:\\farji\\img.txt");
			fileWri=new FileWriter(file);
			Bufferwri=new BufferedWriter(fileWri);
			
			Bufferwri.write(name);
			Bufferwri.write(age);
			Bufferwri.flush();
			Bufferwri.close();
			System.out.println("File Write Done");
			
		} catch (IOException e) {
			System.out.println(e);
			
		}
	}

}
