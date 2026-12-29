package Jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateStudent1 {
	public static void main(String[] args) {
		String sql="UPDATE student1 SET id = ? WHERE id = ?";
		try(Connection con = DBConnection1.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setInt(1,3);
			ps.setInt(2,4);
			int result = ps.executeUpdate();
			if(result>0) {
				System.out.println("Student Update Successfully!");
			}else {
				System.out.println("Student Not Found!");
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
