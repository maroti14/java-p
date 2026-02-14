package a;

import java.io.File;
import java.io.IOException;

public class FileC {
	
	public static void main(String[] args) {
		
		File file = new File("D:\\crushed\\st.txt");
		try {
			
			file.createNewFile();
			System.out.println("File is Created....");
		}catch(IOException e) {
			System.out.println(e);
		}
	}

}
