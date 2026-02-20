package databasecreation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class dbcreation {
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/";
	private static final  String username="root";
	private static final  String password="root";
		public static void main(String[] args) {
		try {
			Scanner sc=new Scanner(System.in);
			
			Class.forName(driver);
			Connection conn = DriverManager.getConnection(url,username,password);
			System.out.println("enter database name");
			String sql="create database "+sc.next();
			PreparedStatement pmst = conn.prepareStatement(sql);
			int i=pmst.executeUpdate();
			if(i>0) {
				System.out.println("Database created");
			}
			else {
				System.out.println("Database not created");
			}
			pmst.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}