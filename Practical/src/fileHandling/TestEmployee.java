package fileHandling;

import java.io.FileNotFoundException;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectOutputStream;

public class TestEmployee {
	
	public static void main(String[] args) {
		Employee e1=new Employee("Maroti", 22);
		try {
			FileOutputStream fos=new FileOutputStream("D:\\java\\Practical\\Emp_info.txt");
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			oos.writeObject(e1);
			oos.flush();
			oos.close();
			fos.close();
			System.out.println("object created");
		}catch(FileNotFoundException e) {
			System.out.println(e);
		}catch(NotSerializableException e){
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
	}

}
