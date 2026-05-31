package jdbc;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class createQuery 
{
	public static void main(String[] args) 
	{
		try
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/studentsdb";
		String username="root";
		String password="swaroop@123";
		
	Connection con = DriverManager.getConnection(url,username,password);
	
	String q ="insert into stud1(tid,tname,tsalary)values(?,?,?)";
	//get the PreparedStatement object
	PreparedStatement pstmt=con.prepareStatement(q);
	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	System.out.println("enter ID :");
	int id=Integer.parseInt(br.readLine());
	System.out.println("enter Name :");
	String name=br.readLine();
	System.out.println("enter Salary :");
	int sal=Integer.parseInt(br.readLine());
	pstmt.setInt(1,id);
	pstmt.setString(2,name);
	pstmt.setInt(3,sal);
	pstmt.executeUpdate();
	System.out.println("Inserted...");
	//con.close();
	//create a statement:
	//Statement stmt=con.createStatement();
	//stmt.executeUpdate(q);
	//System.out.println("Table created in Database..");
	con.close();
	}catch(Exception e){
		 
		}
}
}