package jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertQuery {
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/studentsdb";
			String username = "root";
			String password = "swaroop@123";
			
			Connection con = DriverManager.getConnection(url, username, password);
			String q = "Create table stud1(tid int(20)primary key, tname varchar(30), tsalary int(20))";
			
			Statement stmt = con.createStatement();
			stmt.executeUpdate(q);
			System.out.println("Table Created In Database..");
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
