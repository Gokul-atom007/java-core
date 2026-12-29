package JDBC;
import java.sql.Connection;
public class TestConnection {
public static void main(String[] args) {
	Connection con=DBConnection.getConnection();
	if(con!=null) {
		System.out.println("jdbc connection success");
	}
	else {
		System.out.println("not connected");
	}
}
}
