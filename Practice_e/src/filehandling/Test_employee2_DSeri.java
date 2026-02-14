package filehandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;

public class Test_employee2_DSeri {
	
	public static void main(String[] args) {
		
		try {
			File file=new File("D:\\MTT\\Employee.txt");
			FileInputStream fis=new FileInputStream(file);
			ObjectInputStream ois=new ObjectInputStream(fis);
			Object o=ois.readObject();
			Employee e1=(Employee) (o);
			System.out.println("NAme - - > "+e1.getName());
			System.out.println("Age - - > "+e1.getSal());
			System.out.println("Read object");
		}catch(FileNotFoundException e) {
			System.out.println(e);
		}catch(NotSerializableException e) {
			System.out.println(e);
		}catch(ClassNotFoundException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
		
	}

}
