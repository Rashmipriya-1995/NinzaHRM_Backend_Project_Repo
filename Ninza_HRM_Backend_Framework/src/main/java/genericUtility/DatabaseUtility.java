package genericUtility;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class DatabaseUtility {
	static Connection conn; // declare globally
	static ResultSet result;

	static FileUtility fUtil=new FileUtility();
	
	public void getDbConnection() throws SQLException, IOException
	
	{
		
			Driver driver=new Driver();
		
			DriverManager.registerDriver(driver);
		
			conn=DriverManager.getConnection(fUtil.getDataFromPropertiesFile("DataBaseUrl"),fUtil.getDataFromPropertiesFile("DB_Username"),fUtil.getDataFromPropertiesFile("DB_Password"));
		
	}
	
	public void closeDbConnection() throws SQLException
	{
		
			conn.close();
		
	}
	public ResultSet executeSelectQuery(String query) throws SQLException
	{
		
			Statement stat = conn.createStatement();
			result=stat.executeQuery(query);
		
		return result;
	}
	
	public int executenonSelectQuery(String query)
	{
		int result=0;
		try {
			Statement stat = conn.createStatement();
			result=stat.executeUpdate(query);
		}
		catch(Exception e) {
		}
		return result;
	}
	public boolean  executeQueryVerifyAndGetData(String query, int columnName, String expectedData) throws SQLException {
		boolean flag=false;
		result= conn.createStatement().executeQuery(query);
		while(result.next()) {
			if(result.getString(columnName).equals(expectedData)) {
				flag=true;
				break;
			}
		}
		if(flag) {
			System.out.println(expectedData + "===>data is verified in database table");
			return true;
		}
		else {
			System.out.println(expectedData + "===>data is not verified in database table");
			return false;
		}

	}
	
	
}
