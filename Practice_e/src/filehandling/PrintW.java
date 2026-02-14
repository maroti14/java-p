package filehandling;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

public class PrintW {
	
	public static void main(String[] args) {
		try {
			PrintWriter a1 = new PrintWriter(new File("D:\\farji\\img.txt"));
//			a1.append("i Am java devloper");
			a1.write("I am not java");
			a1.flush();
			a1.close();
			
			System.out.println("Data Writu done");
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
