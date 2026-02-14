package arraylist1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class File__Reader {
	
	public static void main(String[] args) {
		
		try {
			FileReader a=new FileReader(new File("D:\\java\\Practical\\mt.txt"));
			int c=a.read();
			while(c!= -1) {
				char ch =(char )(c);
				System.out.println(ch);
				c=a.read();
//				System.out.println("File Reader");
			}
			a.close();
		}catch(FileNotFoundException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
		
	}

}
