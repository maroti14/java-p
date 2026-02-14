package a;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;

public class EmployeeDseri {
	
	public static void main(String[] args) {
		Employee e1 = new Employee("rk", 45);
		try {
			FileInputStream fos=new FileInputStream(new File("D:\\crushed\\st.txt"));
			ObjectInputStream os= new ObjectInputStream(fos);
			Object o = os.readObject();
			Employee b1 = ( Employee) (o);
			System.out.println(b1.getName());
			System.out.println(b1.getSalary());
			System.out.println("done");
		} catch (FileNotFoundException e) {
			System.out.println(e);
		}catch(NotSerializableException e) {
			System.out.println(e);
		}catch(ClassNotFoundException e) {
			System.out.println(e);
		}
		catch(IOException e) {
			System.out.println(e);
		}
	}

}
