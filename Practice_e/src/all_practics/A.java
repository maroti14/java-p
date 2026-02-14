package all_practics;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

public class A {
	

	public static void main(String[] args) {
		
		File file = new File("D:\\farji\\img.txt");
		
		try {
			FileOutputStream a1 = new FileOutputStream(file);
			a1.write(10000);
			a1.flush();
			a1.close();
			System.out.println("Enter file is created");
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}

}
