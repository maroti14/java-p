package a;

import java.io.File;
import java.io.FileOutputStream;

public class FileWri {
	
	public static void main(String[] args) {
		File file = new File("D:\\crushed\\st.txt");
//		FileOutputStream a1=null;
		
		try {
			FileOutputStream a1 = new FileOutputStream(file);
			a1.write(1000);
			a1.flush();
			a1.close();
			System.out.println("File Wri");
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
