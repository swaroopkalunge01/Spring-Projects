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

@WebServlet("/ValidateServlet1")
public class ValidateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public ValidateServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter pw=response.getWriter();
		String u=request.getParameter("uname");
		String p=request.getParameter("pass");
		 User obj=new User();
		UserDao dao;
		try {
			dao=new UserDao();
			boolean r=dao.ValidateUser(obj);
			if(r){
				pw.write("Login Sucessful");
			}
			else
				pw.write("Invalid Credentials");
			request.getRequestDispatcher("index.html").include(request, response);
		}
		catch(ClassNotFoundException | SQLException e){
			e.printStackTrace();
		}
	}
}