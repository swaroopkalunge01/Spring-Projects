package jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class myFirst {
    public static void main(String[] args) throws ClassNotFoundException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/studentsdb";
            String username = "root";
            String password = "swaroop@123";

            Connection con = DriverManager.getConnection(url, username, password);
            Statement st = con.createStatement();

            // ✅ Corrected INSERT query
            long i = st.executeUpdate("INSERT INTO stud1 (tid, tname, tsalary) VALUES (2, 'hari', 2000)");

            if (i > 0) {
                System.out.println("Record inserted...");
            } else {
                System.out.println("Something went wrong...");
            }

            ResultSet rs = st.executeQuery("SELECT * FROM stud1");

            // ✅ Use correct column names: tid and tname
            while (rs.next()) {
                int id = rs.getInt("tid");
                String name = rs.getString("tname");
                int tsalary = rs.getInt("tsalary");
                System.out.println(id + ":" + name+":"+tsalary);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
