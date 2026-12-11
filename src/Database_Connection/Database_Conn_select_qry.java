package Database_Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Database_Conn_select_qry {

	public static void main(String[] args) throws SQLException {


		String url = "jdbc:mysql://localhost:3306/company";
		String username = "root";
		String password = "Mysql@123";
		String qry_1 = "select * from emp where emp_id = 100 ;";

		Connection con = DriverManager.getConnection(url, username, password);
		
		Statement stmt = con.createStatement();
		
		ResultSet result = stmt.executeQuery(qry_1);
		
		while(result.next())
		{
			String name = result.getString("emp_name");
			int id = result.getInt("emp_id");
			int mngr_id = result.getInt("mngr_id");
			int salary = result.getInt("salary");
			int dept_id = result.getInt("dept_id");
			String city = result.getString("city");
			
			System.out.println(name+"||"+id+"||"+mngr_id+"||"+salary+"||"+dept_id+"||"+city);
		}
		
	}

}
