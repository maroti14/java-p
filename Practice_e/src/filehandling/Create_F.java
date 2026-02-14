package filehandling;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Create_F {
	
	public static void main(String[] args) {
		
		File file=new File("D:\\MTT\\maroti.txt");
//		FileOutputStream fos=null;
		try {
			file.createNewFile();
//			fos=new FileOutputStream(file);
//			fos.write(1000);
//			fos.flush();
//			fos.close();
			System.out.println("File is Created ....");
			
		} catch (IOException e) {
			System.out.println(e);
		}
	}

}
