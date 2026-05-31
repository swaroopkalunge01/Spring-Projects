package jdbc;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class image1 {
    public static void main(String[] args) {
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish the connection (ensure your DB name and credentials are correct)
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/image", "root", "swaroop@123");
            
            // Prepare SQL query
            String q = "INSERT INTO images(pic) VALUES(?)";
            PreparedStatement pstmt = con.prepareStatement(q);

            // Load the image file (replace with the actual path to your image)
            FileInputStream fis = new FileInputStream("E:\\eclipse-workspace\\flower.PNG");

            // Set the binary stream for the image
            pstmt.setBinaryStream(1, fis, fis.available());

            // Execute the update
            pstmt.executeUpdate();

            System.out.println("Image inserted successfully!");

            // Close resources
            fis.close();
            pstmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
