package jdbc;

import java.awt.Image;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Blob; // Correct Blob import

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class helperimage {

    // This method returns an ImageIcon by fetching image (blob) from DB using ID
    public static ImageIcon getImageIconById(int id, Connection con) {
        ImageIcon icon = null;

        try {
            // Prepare SQL query
            String q = "SELECT pic FROM images WHERE id = ?";
            PreparedStatement pstmt = con.prepareStatement(q); // PreparedStatement declaration
            pstmt.setInt(1, id); // Set ID in query

            ResultSet set = pstmt.executeQuery(); // Execute query

            if (set.next()) {
                // Retrieve blob from result set
                Blob b = set.getBlob("pic");

                // Convert blob to input stream
                InputStream is = b.getBinaryStream();

                // Convert input stream to Image
                Image image = ImageIO.read(is);

                // Create ImageIcon
                icon = new ImageIcon(image);
            }
        } catch (Exception e) {
            e.printStackTrace(); // Print error if any
        }
        return icon;
    }
}
