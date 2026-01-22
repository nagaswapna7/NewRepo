package practice_JDBC_Basics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class ExecuteNonSelectQueryTest {

	public static void main(String[] args) throws SQLException 
	{
		//1. Load / Register the data base driver
		Driver driverref = new Driver();
		DriverManager.registerDriver(driverref);
				
				
		//2. Connect to database
		Connection connectionobj = DriverManager.getConnection("jdbc:mysql://localhost:3306/world", "root", "Swapnan7@");
		System.out.println("======Done======");
				
				
		//3. create sql statement
		Statement statementobj = connectionobj.createStatement();
				
				
		//4. execute non-select query and get result
		int result = statementobj.executeUpdate("INSERT INTO COUNTRY VALUES('LOP', 'ModelState', 'Europe', 'Eastern Europe', 181200, 1993, 2200000, 69.7, 8900.00, 8600.00, 'Modelia', 'Republic', 'Ivan Petrov', 9991, 'MS')");
		System.out.println(result);
		
		//5. close the connection
		connectionobj.close();
	}

}
