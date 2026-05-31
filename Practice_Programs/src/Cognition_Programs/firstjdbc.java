package Cognition_Programs;
import java.sql.Connection;
import java.sql.DriverManager;

public class firstjdbc {

    public static void main(String[] args) {
        try {
            // Step 1: Load the MySQL JDBC driver (optional in newer JDBC versions)
           // Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Connection details
            String url = "jdbc:mysql://localhost:3306/studentsdb"; // replace with your DB name
            String user = "root";
            String password = "swaroop@123";

            // Step 3: Establish the connection
            Connection con = DriverManager.getConnection(url, user, password);

            // Step 4: Check connection
            if (con.isClosed()) {
                System.out.println("Connection is closed.");
            } else {
                System.out.println("✅ Connection created successfully!");
            }

            // Step 5: Close the connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
