package DatabaseUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtility {
	Connection conn;
	public void getConnection(String url,String un,String pswd) throws SQLException {
		conn=DriverManager.getConnection(url,un,pswd);
		
	}
	public void getConnection() throws SQLException {
		conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/projects","root","pswd");
		
	}
	public ResultSet executeSelectQuery(String selectQuery) throws SQLException {
		Statement stat=conn.createStatement();
		ResultSet resultset=stat.executeQuery(selectQuery);
		return resultset;
	}
	public int executeNonSelectQuery(String nonSelectQuery) throws SQLException {
		Statement stat=conn.createStatement();
		int result=stat.executeUpdate(nonSelectQuery);
		return result;
	}
	public void closeConnection() throws SQLException {
		if(conn!=null) {
			conn.close();
		}
	}
}
