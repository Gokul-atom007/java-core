package Jdbc;
import java.sql.Connection;
public class TestConnection1 {
public static void main(String[] args) {
	Connection con=DBConnection1.getConnection();
	if(con!=null) {
		System.out.println("jdbc connection success");
	}
	else {
		System.out.println("not connected");
	}
}
}
