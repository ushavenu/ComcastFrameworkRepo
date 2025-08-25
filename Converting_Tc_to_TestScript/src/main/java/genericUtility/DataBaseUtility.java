package genericUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.Test;

import com.mysql.jdbc.Driver;

public class DataBaseUtility {
	
	
	Connection conn;
@Test
public void  getconnection() 
{
try 
{
	Driver driver=new Driver();
	DriverManager.registerDriver(driver);
	 conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root@%", "root");
}
 catch (Exception e) {
}

}
public void closedatabaseconn() throws SQLException 
{
	conn.close();
}


public ResultSet executeSelectQuery(String query) throws SQLException
{
	Statement stmt = conn.createStatement();
	ResultSet result = stmt.executeQuery(query);
	return result;
}


public int executeNonSelectQuery(String query) throws SQLException
{
	Statement stmt = conn.createStatement();
	int result = stmt.executeUpdate(query);
	return result;
}


}