package com.filehandling;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

public class File_Printer {
	
	public static void main(String[] args) {
//		File file=new File(null);
		
		try {
			PrintWriter a1=new PrintWriter(new File("D:\\java\\Practical\\mt.txt"));
			a1.write("Hello java");
			a1.append("-----Hiii");
			a1.flush();
			a1.close();
			System.out.println("File Write Done");
		}catch(IOException e) {
			System.out.println(e);
		}
		
	}

}
