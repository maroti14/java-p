package a;

import java.io.File;
import java.io.FileWriter;

public class FileW {
	
	public static void main(String[] args) {
		try {
			FileWriter a1 = new FileWriter(new File("D:\\crushed\\st.txt"),true);
//			a1.append("helo java how are you  ");
			a1.write("I am good Whtt about tou");
			a1.flush();
			a1.close();
			System.out.println("Done");
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
