package MODEL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public  class UserDao implements DBService{
String driver="com.mysql.cj.jdbc.Driver",
url="jdbc:mysql://localhost:3306/db",
user="root",pass="Swaroop@123";
PreparedStatement ps;
Connection con=null;

public Connection getConnection() throws SQLException, ClassNotFoundException{
	Class.forName(driver);
	con=DriverManager.getConnection(url,user,pass);
	return con;
}

public UserDao() throws ClassNotFoundException, SQLException {
	con=getConnection();
}

public Boolean registerUsers(User obj) throws SQLException{
	int ans=0;
	ps=con.prepareStatement("Insert into registration values(?,?)");
	ps.setString(1,obj.getUname());
	ps.setString(2,obj.getPass());
	ans=ps.executeUpdate();
	if(ans>0)
		return true;
	else
		return false;
}

public boolean ValidateUser(User obj) throws SQLException{
	ps=con.prepareStatement("select * from registration where username=? and password=?");
	ps.setString(1,obj.getUname());
	ps.setString(2,obj.getPass());
	ResultSet rs=ps.executeQuery();
	if(rs.next())
			return true;
	else
		return false;
}
}