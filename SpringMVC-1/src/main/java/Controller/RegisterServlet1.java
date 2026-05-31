package Controller;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import MODEL.User;
import MODEL.UserDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public RegisterServlet1() {
        super();
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter pw=response.getWriter();
		String u=request.getParameter("uname");
		String p=request.getParameter("pass");
		 User obj=new User(u,p);
		UserDao dao;
		try {
			dao=new UserDao();
			boolean r=dao.registerUsers(obj);
			if(r)
			{
				pw.write("registration sucessful..");
				pw.write("<br><a href='index.html'>Back to login</a>");
			}
			else
				pw.write("users not Registered");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}