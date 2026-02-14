package com.filehandling;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Data_Write {
	public static void main(String[] args) {
		File a=new File("Hello.txt");
		FileOutputStream fos=null;
		
		try {
			fos=new FileOutputStream(a);
			fos.write(100000);
			fos.flush();
			fos.close();
			System.out.println("close");
		}catch (IOException e) {
			System.out.println(e);
		}
	}

}
