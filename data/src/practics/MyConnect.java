package practics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MyConnect {
	
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Class Loaded");
			Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/collage","root","627684");
			System.out.println("Connection Succsfully");
			String query = "select * from student";
			Statement s = c.createStatement();
			ResultSet set =s.executeQuery(query);
			while(set.next()) {
				System.out.println("id - > "+set.getInt(1)+"--> name --> "+set.getString(2));
				
			}
			
			s.close();
			c.close();
			
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		}catch(SQLException e) {
			System.out.println(e);
		}
		
		
	}

}
