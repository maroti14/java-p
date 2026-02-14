package practics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Myconnect2 {
	
	String Driver_Class_Path="com.mysql.cj.jdbc.Driver";
	String db_url="jdbc:mySQL://localhost:3306/";
	
	String username="root";
	String password="627684";
	String db_name="collage";
	
	Connection  connect=null;
	Statement statement=null;
	String query =null;
	
	public Myconnect2() {
		GetConnection1();
		InsetData1();
		
	}
	
	void InsetData1() {
		try {
			query="(update student set name='ak' where id = 107)";
			statement=connect.createStatement();
			statement.executeUpdate(query);
			statement.close();
			connect.close();
			System.out.println("Data Updated");
			
		} catch (SQLException e) {
			System.out.println(e);
		}
	}
	
	void GetConnection1() {
		try {
			Class.forName(Driver_Class_Path);
			System.out.println("Clssss");
			connect=DriverManager.getConnection(db_url+db_name,username,password);
			
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		}catch(SQLException e) {
			System.out.println(e);
		}
		
	}
	
	
	public static void main(String[] args) {
		
		Myconnect2 a1 = new Myconnect2();
		
	}

}
