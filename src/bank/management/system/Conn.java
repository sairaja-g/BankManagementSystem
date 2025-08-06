package bank.management.system;

import java.sql.*;

public class Conn {
	
	Connection connection;
	
	Statement statement;
	
   public Conn() {
	   
	   try {
		   
		  connection=DriverManager.getConnection("jdbc:mysql://Localhost:3306/bankSystem","root","sairaja-g");
		  
		  statement=connection.createStatement();
		   
		   
	   }catch(Exception e) {
		   e.printStackTrace();
		   
	   }
   }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
