package filehandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileW {
	
	public static void main(String[] args) {
		try {
			FileWriter a1 =new FileWriter(new File("D:\\farji\\img.txt"),true);
//			a1.append("Hell how Arae yp");
//			a1.write("I am good whwt about you");
			a1.append("A im  allo good");
			a1.flush();
			a1.close();
			System.out.println("File done ");
		} catch (IOException e) {
			e.printStackTrace();
			
		}
	}

}
