package data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class MyConnection2 {
	String Driver_Class_path = "com.mysql.cj.jdbc.Driver";
	String db_url="jdbc:mySQL://localhost:3306/";
	String username="root";
	String password="627684";
	String db_name="emp";
	Connection connect=null;
	Statement statement=null;
	String query=null;
	
	public MyConnection2() {
		getConnection();
		insrtData();
		
	}
	
	void insrtData() {
		try {
			query="insert into employee values (112,'kaka','pune',20000,'java',23)";
			statement=connect.createStatement();
			statement.executeUpdate(query);
			statement.close();
			connect.close();
			System.out.println("Data insert");
			
		} catch (SQLException e) {
			System.out.println(e);
			
		}
		
	}
	
	void getConnection() {
		try {
			Class.forName(Driver_Class_path);
			connect=DriverManager.getConnection(db_url+db_name,username,password);
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		}catch(SQLException e) {
			System.out.println(e);
		}
	}
	public static void main(String[] args) {
		MyConnection2 m1=new MyConnection2();
	}

}
