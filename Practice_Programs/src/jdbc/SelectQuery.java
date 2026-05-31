package jdbc;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
public class SelectQuery {
	public static void main(String[] args) {
		try {
			Connection con = ConnectionProvider.getConnetion();
			String quary = "select * from stud1";
			Statement st = con.createStatement();
			ResultSet set = st.executeQuery(quary);
			
			while(set.next()) {
				int id = set.getInt(1);
				String name = set.getString(2);
				int sal = set.getInt(3);
				System.out.println(id+":"+name+":"+sal);
			}
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}