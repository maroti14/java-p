package filehandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class File_Writer1 {
	
	public static void main(String[] args) {
		try {
			FileWriter a1=new FileWriter(new File("D:\\MTT\\maroti.txt"),true);
			//a1.write("hello java progaramer how arre you ");
			a1.write("I am a good what about you");
			a1.flush();
			a1.close();
			System.out.println("File Writer Done ....");
		}catch(IOException e) {
			System.out.println(e);
		}
	}

}
