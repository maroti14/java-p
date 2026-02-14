package practics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class A {
	
	
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded");
			Connection connectio=DriverManager.getConnection("jdbc:mysql://localhost:3306/Col","root","627684");
			System.out.println("Connection Done");
			String query="Select * from Student";
			Statement statement=connectio.createStatement();
			ResultSet set = statement.executeQuery(query);
			while(set.next()) {
				System.out.println("Id -- > "+set.getInt(1)+"Name -- > "+set.getString(2));
			}
			
		} catch (Exception e) {
			
		}
	}

}
