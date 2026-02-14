package a;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectOutputStream;

public class Employee_Seri {
	
	public static void main(String[] args) {
		
		Employee a1 =new Employee("rohan", 32);
		
		try {
			FileOutputStream fos=new FileOutputStream(new File("D:\\crushed\\st.txt"));
			ObjectOutputStream oos= new ObjectOutputStream(fos);
			oos.writeObject(a1);
			oos.flush();
			oos.close();
			fos.close();
			System.out.println("object Write Done");
		} catch (FileNotFoundException e) {
			System.out.println(e);
		}catch(NotSerializableException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
		
	}

}
