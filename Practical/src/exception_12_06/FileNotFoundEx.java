package exception_12_06;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileNotFoundEx {
	
	public static void main(String[] args) throws Throwable {
		
		FileNotFoundEx f1=new FileNotFoundEx();
		f1.add1();
		
	}
	public void add1()throws Exception {
		add2();
		
	}
	public void add2()throws IOException  {
		add3();
		
	}
	public void add3() throws FileNotFoundException  {
		FileInputStream e1=new FileInputStream("maroti.txt");
	}

}
