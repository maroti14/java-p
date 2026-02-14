package all_practics;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class CreateFil {
	
	public static void main(String[] args) {
		File a1 = new File("D:\\Revision\\maroti.txt");
		FileOutputStream fos = null;
		try {
			fos=new FileOutputStream(a1);
			fos.write(10000);
			fos.flush();
			fos.close();
			System.out.println("File IS created");
		}catch(IOException e) {
			e.printStackTrace();
		}
	}

}
