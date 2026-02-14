package fileHandling;

import java.io.FileReader;
import java.io.IOException;

public class Reader {
	
	public static void main(String[] args) {
		
		try {
			FileReader b=new FileReader("maroti.txt");
			int c=b.read();
			while(c!= -1) {
				char ch=(char)(c);
				System.out.println(ch);
				c=b.read();
			}
			System.out.println("read");
			}catch (IOException e) {
				System.out.println(e);
			}
	}

}
