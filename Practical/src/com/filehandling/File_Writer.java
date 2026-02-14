package com.filehandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class File_Writer {
	
	public static void main(String[] args) {
		try {
			FileWriter a=new FileWriter(new File("D:\\java\\Practical\\mt.txt") ,true);
//			a.write("I am java progaram");
			a.write("  i am maroti");
			a.flush();
			a.close();
			System.out.println("File write");
		}catch(IOException e) {
			System.out.println(e);
		}
	}

}
