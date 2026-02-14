package practics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Prapared1 {
	
	String Driver_Class_Path="com.mysql.cj.jdbc.Driver";
	String db_url="jdbc:mySQL://localhost:3306/";
	
	String username="root";
	String password="627684";
	String db_name="collage";
	
	Connection  connect=null;
	PreparedStatement statement=null;
	String query =null;
	
	public Prapared1() {
		GetConnection2();
//		InsetData2();
		
	}
	
//	void InsetData2() {
//		try {
//			query="(update student set name= ? where city = ?)";
//			statement=connect.prepareStatement(query);
//			statement.setString(2, "MAroti");
//			statement.setString(1, "PUNE");
//			statement.executeUpdate();
//			
//			statement.close();
//			connect.close();
//			System.out.println("Data Updated");
//			
//		} catch (SQLException e) {
//			System.out.println(e);
//		}
//	}
//	
	void GetConnection2() {
		try {
			
			String name1="Maroti";
			int id1 =107; 
			Class.forName(Driver_Class_Path);
		
			
			connect=DriverManager.getConnection(db_url+db_name,username,password);
			query="(update student set name= ? where id = ?)";
			statement.setInt(1, id1);
			statement.setString(2, name1);
			
//			statement=connect.prepareStatement(query);
			int y =statement.executeUpdate();
			if(y>0) {
				System.out.println("Up");
			}else {
				System.out.println("Not");
			}
			statement.close();
			connect.close();
			System.out.println("Data Updated");
			
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		}catch(SQLException e) {
			System.out.println(e);
		}
		
	}
	
	public static void main(String[] args) {
		Prapared1 a1 =new Prapared1();
	}

}
