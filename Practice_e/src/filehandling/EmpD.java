package filehandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectOutputStream;

public class EmpD {
	
	public static void main(String[] args) {
		EmpS a1 = new EmpS("Maroti", 15000);
		
		try {
			
			FileOutputStream fos = new FileOutputStream ("D:\\farji\\employee.txt");
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(a1);
			oos.flush();
			oos.close();
			fos.close();
			System.out.println("Object Write Done");
			
		} catch (FileNotFoundException e) {
			System.out.println(e);
			
		}catch(NotSerializableException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
	}

}
