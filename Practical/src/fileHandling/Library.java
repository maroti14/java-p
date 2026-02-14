package fileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public class Library implements Serializable {
	


		
		ArrayList<Book> a=new ArrayList<Book>();
		
		void AddBook(Book b) {
			a.add(b);
			
		}
		
		void remove(int ISBN) {
			
			a.remove(ISBN);
		    
			
		}
		
		void List() {
			Iterator aa=a.iterator();
			while(aa.hasNext()) {
				System.out.println(aa.next());
			}
		}
		
		void saveLibrary() {
			try {
				
				FileOutputStream fos=new FileOutputStream("library.txt");
				ObjectOutputStream oos=new  ObjectOutputStream(fos);
				oos.writeObject(a);
				fos.close();
				oos.close();
				System.out.println("states stored");
			} catch (Exception e) {
				// TODO: handle exception
			}
		
			
			
				
				
			
	
		}
		
		void LoadLibrary() {
			try {
				FileInputStream f1=new FileInputStream("library.txt");
				ObjectInputStream f2=new ObjectInputStream(f1);
				ArrayList<Book> list = (ArrayList<Book>) f2.readObject();
				System.out.println(list);
				
			} catch (Exception e) {
				// TODO: handle exception
			}
		
			
			
		}
			


		@Override
		public String toString() {
			return "Library [a=" + a + "]";
		}
}
