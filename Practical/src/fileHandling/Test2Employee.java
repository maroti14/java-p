package fileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Test2Employee {
	
	public static void main(String[] args) {
		try {
			File file=new File("D:\\java\\Practical\\Emp_info.txt");
			FileInputStream fis=new FileInputStream(file);
			ObjectInputStream ois=new ObjectInputStream(fis);
			Object o=ois.readObject();
			Employee e1=(Employee) (o);
			System.out.println("name --> "+e1.getName());
			System.out.println("sal--> "+e1.getSalary());
		}catch(FileNotFoundException e) {
			System.out.println(e);
		}catch(NotSerializableException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}catch(ClassNotFoundException e) {
			System.out.println(e);
		}
	}

}
