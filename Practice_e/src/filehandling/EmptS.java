package filehandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;

public class EmptS {
	
	public static void main(String[] args) {
		
		try {
			
			File file = new  File("D:\\farji\\employee.txt");
			FileInputStream fis = new FileInputStream(file);
			ObjectInputStream ois = new ObjectInputStream(fis);
			
			Object o = ois.readObject();
			EmpS e1 = (EmpS) (o);
			System.out.println(e1.getName());
			System.out.println(e1.getSalary());
			
			
			
		} catch (FileNotFoundException e) {
			System.out.println(e);
		}catch(NotSerializableException e) {
			System.out.println(e);
		}catch(ClassNotFoundException e ) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
		
	}

}
