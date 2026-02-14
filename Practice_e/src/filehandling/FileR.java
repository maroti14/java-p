package filehandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileR {
	
	public static void main(String[] args) {
		try {
			FileReader a1 = new FileReader(new File("D:\\farji\\img.txt"));
			int c= a1.read();
			
			while(c!= -1) {
				char ch =(char) (c);
				System.out.println(ch);
				c=a1.read();
			}
		} catch (FileNotFoundException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
	}

}
