package data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MyConnection {	
	public static void main(String[] args) {
		try {
			// step : 1 Driver Class load
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded");
			//Step 2 Established connection
			Connection connect=DriverManager.getConnection("jdbc:mySQL://localhost:3306/emp","root", "627684");
			System.out.println("Coneection Sucssfull");
			// 3 Create the Required Statement;
			String query="select * from employee";
			// 4 Prepare the Required SQL statement
			Statement statement=connect.createStatement();
			// 5 Submit the SQL statement to Database
			ResultSet set=statement.executeQuery(query);
			// 6 Process the Results
			while(set.next()) {
				System.out.println("id -- > "+set.getInt(1)+"- > name -- > "+set.getString(2));
			}
			statement.close();
			connect.close();
		}catch(ClassNotFoundException e) {
			System.out.println(e);
		}catch(SQLException e  ) {
			System.out.println(e);
		}
	}

}
