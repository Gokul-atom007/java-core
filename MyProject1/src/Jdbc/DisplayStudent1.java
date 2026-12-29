package Jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class DisplayStudent1 {
	public static void main(String[] args) {
		String sql ="SELECT * FROM student1";
		try(Connection con = DBConnection1.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()){
			while(rs.next()) {
				System.out.println("ID:"+
			rs.getInt("id"));
				System.out.println("Name:"+
				rs.getString("name"));
				System.out.println("Roll:"+
				rs.getInt("roll"));
				System.out.println("Marks:"+
				rs.getInt("marks"));
				System.out.println("-------------------");
				}
		}
		catch(SQLException e){
				e.printStackTrace();
				
			
		}
	}
}

