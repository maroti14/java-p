package fileHandling;

import java.io.File;
import java.io.IOException;

public class FileC {
	
	public static void main(String[] args) {
		File file=new File("maroti.txt");
		
		try {
			file.createNewFile();
			System.out.println("file createsd");
		}catch(IOException e) {
			System.out.println(e);
		}
		
	}

}
