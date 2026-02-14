package fileHandling;

import java.io.File;
import java.io.IOException;

public class FileCreate {
	
	public static void main(String[] args) {
		File file=new File("talware.txt");
		
		try {
			file.createNewFile();
			System.out.println("File Creat00ed");
		}catch(IOException e) {
			System.out.println(e);
		}
	}
}
