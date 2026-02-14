package practicemock;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Demo {
int id;
String name;
String college;
public void insert() throws IOException {
	Scanner sc = new Scanner(System.in);
	BufferedReader br=new BufferedReader(new  InputStreamReader(System.in));
	System.out.println("enter id");
	id=sc.nextInt();
	System.out.println("enter name");
	name=br.readLine();

	System.out.println("enter college name");
	college=sc.next();
	
	display();
}
	public void display() {
	
	System.out.println("id is: "+id);
	System.out.println("name is: "+name);
	System.out.println("college name is: "+college);
}
	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub

		Demo obj = new Demo();
		obj.insert();
		
	}

}
