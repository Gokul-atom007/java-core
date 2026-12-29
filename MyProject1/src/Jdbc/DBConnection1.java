package Jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection1 {
	private static final String URL="jdbc:mysql://localhost:3306/student_db";
	private static final String USER="root";
	private static final String PASSWORD="Goku@292007";
	public static Connection getConnection() {
		Connection con=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(URL,USER,PASSWORD);
			
			System.out.println("data base created");
		}
		catch(ClassNotFoundException | SQLException e){
			e.printStackTrace();
		}
		return con;
		
	}
}

