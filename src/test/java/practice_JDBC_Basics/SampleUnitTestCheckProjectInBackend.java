package practice_JDBC_Basics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;

public class SampleUnitTestCheckProjectInBackend
{
	@Test
	public void projectCheckTest() throws SQLException
	{
		
		String expectedContinentName = "Antarctica";
		boolean flag = false;
		
		//1. Load / Register the data base driver
		Driver driverref = new Driver();
		DriverManager.registerDriver(driverref);
				
				
		//2. Connect to database
		Connection connectionobj = DriverManager.getConnection("jdbc:mysql://localhost:3306/world", "root", "Swapnan7@");
		System.out.println("======Done======");
				
				
		//3. create sql statement
		Statement statementobj = connectionobj.createStatement();
				
				
		//4. execute select query and get result
		ResultSet resultsetobj = statementobj.executeQuery("select * from country");
//		resultsetobj.next();
//		System.out.println(resultsetobj.getString(9));
//		resultsetobj.getString("");
//		resultsetobj.getInt(6);
//		resultsetobj.getInt("");
				
		while (resultsetobj.next()) 
		{
//			System.out.println(resultsetobj.getString(1) + "\t" + 
//			resultsetobj.getString(2) + "\t" + resultsetobj.getString(3) + "\t" +
//			resultsetobj.getString(4) + "\t" + resultsetobj.getDouble(5) + "\t" + 
//			resultsetobj.getInt(6) + "\t" + resultsetobj.getInt(7) + "\t" + 
//			resultsetobj.getDouble(8) + "\t" + resultsetobj.getDouble(9) + "\t" +
//			resultsetobj.getDouble(10) + "\t" + resultsetobj.getString(11) + "\t" + 
//			resultsetobj.getString(12) + "\t" + resultsetobj.getString(13) + "\t" +
//			resultsetobj.getInt(14) + "\t" + resultsetobj.getString(15) + "\t");
			
			String actContinentName = resultsetobj.getString(3);
//			System.out.println(actContinentName);
			
			if(actContinentName.equals(expectedContinentName))
			{
				flag = true;
				System.out.println(expectedContinentName + " is available ==> PASS");
			}
			
		}
		
		if(flag == false)
		{
			System.out.println(expectedContinentName + " is not available ==> Fail");
			Assert.fail();
		}
				
		
		//5. close the connection
		connectionobj.close();
	}
}
