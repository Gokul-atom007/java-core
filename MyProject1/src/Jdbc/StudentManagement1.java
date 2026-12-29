package Jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
public class StudentManagement1 {
	public static void main(String[] args) {
		java.util.Scanner sc = new Scanner(System.in);
		System.out.print("Enter Student Name : ");
		String name =sc.nextLine();
		System.out.print("Enter RollNumber : ");
		int roll=sc.nextInt();
		System.out.print("Enter Marks : ");
		int marks=sc.nextInt();
		String sql="INSERT INTO student1"
				+"(name,roll,marks)"
				+"VALUES(?,?,?)";
		try(Connection con= DBConnection1.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
					 
					ps.setString(1, name);
					ps.setInt(2, roll);
					ps.setInt(3, marks);
					int result = ps.executeUpdate();
					
					if(result > 0) {
						System.out.println("Student Inserted Successfully!");
					}
					}catch(SQLException e) {
						e.printStackTrace();
					}
					sc.close();
				
	}

}