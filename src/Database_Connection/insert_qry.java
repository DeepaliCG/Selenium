package Database_Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class insert_qry {

	public static void main(String[] args) throws SQLException {


		String url = "jdbc:mysql://localhost:3306/company";
		String username = "root";
		String password = "Mysql@123";
		String insert_stmt = "insert into emp values(109,\"Emp9\",109,509,1,\"Mumbai\");";
		
		Connection con = DriverManager.getConnection(url, username, password);
		Statement stmt = con.createStatement();
		
		int insertqry = stmt.executeUpdate(insert_stmt);
		

	}

}
