package fileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class Write {
	
	public static void main(String[] args) {
		try {
			FileWriter a=new FileWriter("D:\\java\\Practical\\maroti.txt");
			a.write("hello java");
//			a.flush();
			a.close();
			System.out.println("sss");
		}catch (IOException e) {
			System.out.println(e);
		}
	}

}
