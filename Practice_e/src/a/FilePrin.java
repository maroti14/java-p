package a;

import java.io.IOException;
import java.io.PrintWriter;

public class FilePrin {
	
	public static void main(String[] args) {
		try {
			PrintWriter a1 = new PrintWriter("D:\\crushed\\st.txt");
//			a1.write("heloo java ");
			a1.append("bchdbcsjxscbh");
			a1.flush();
			a1.close();
			System.out.println("File done ");
		} catch (IOException e) {
			System.out.println(e);
		}
	}

}
