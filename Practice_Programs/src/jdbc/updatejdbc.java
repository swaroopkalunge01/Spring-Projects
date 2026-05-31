package jdbc;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class updatejdbc 
{
	public static void main(String[] args)
	{
		try
		{
			Connection con=ConnectionProvider.getConnetion();
			String q="update stud1 set tname=?,tsalary=? where tid=?";
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Enter  name :");
			String name=br.readLine();
			System.out.println("Enter Salary :");
			int sal=Integer.parseInt(br.readLine());
			System.out.println("Enter studId :");
			int id=Integer.parseInt(br.readLine());
			PreparedStatement pstmt=con.prepareStatement(q);
			pstmt.setString(1,name);
			pstmt.setInt(2,sal);
			pstmt.setInt(3,id);
			pstmt.executeUpdate();
			System.out.println("done...");
			con.close();
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}