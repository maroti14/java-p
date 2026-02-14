package data;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class MyConnect {
	
	String database_url,database_name,use_name,pass_word="627684",driver_path;
	
	Connection connect=null;
	public MyConnect() {
		readFile();
		doConnection();
	}
	
	public void doConnection() {
		try {
			Class.forName(driver_path);
			connect=DriverManager.getConnection(database_url+database_name+use_name+pass_word);
			System.out.println("Data connection Done ..");
		} catch (ClassNotFoundException e) {
			System.out.println(e);
			
		}catch(SQLException e) {
			System.out.println(e);
		}
	}
	
	public void readFile() {
		Properties prop=new Properties();
		try {
			File file=new File("data.properties");
			FileInputStream fis=new FileInputStream(file);
			prop.load(fis);
			driver_path=prop.getProperty("Driver_Class_path");
			System.out.println("Driver Class path "+driver_path);
			database_url=prop.getProperty("db_url");
			System.out.println("data url - > "+database_url);
			database_name=prop.getProperty("db_name");
			System.out.println("db name - > "+database_name);
			use_name=prop.getProperty("username");
			System.out.println("user name - > "+use_name);
			pass_word=prop.getProperty("pass_word");
			System.out.println("passwprd - - > "+pass_word);
			
		} catch (FileNotFoundException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
	}
	
	public static void main(String[] args) {
		MyConnect a1=new MyConnect();
	}

}
