
package Project1.Prosql;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Jdbcexample
{

	public static void main (String [] args ) throws SQLException
	{
		String dbURL = "jdbc:mysql://localhost:3306/testdb";
		String user = "root";
		String password = "jananis@456";
		
		try ( Connection conn = DriverManager.getConnection(dbURL , user , password ))
		{
			String sql = "CREATE TABLE student2 " + "( ID INT NOT NULL ,"+ "Name VARCHAR (255),"+"Course VARCHAR(255),"+"Email VARCHAR(255),"+"PRIMARY KEY (ID))";
			
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.executeUpdate();
			
			System.out.println("Table created successfully using prepared statement");
		}
		
		catch (SQLException ex) 
		{
			ex.printStackTrace();
		}
		
	}
}