package Java_Kunal.simpleprograms;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class DatabaseConnectionApp extends JFrame {
    private JTextArea outputArea;
    private JButton connectButton;
    private JButton clearButton;
    private Connection conn = null;

    public DatabaseConnectionApp() {
        setTitle("Database Connection with Exception Handling");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
        
        initUI();
        setVisible(true);
    }

    private void initUI() {
        // Create main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create output area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        
        // Create button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        connectButton = new JButton("Connect to Database");
        clearButton = new JButton("Clear Output");
        
        // Style buttons
        styleButton(connectButton, new Color(70, 130, 180));
        styleButton(clearButton, new Color(220, 20, 60));
        
        buttonPanel.add(connectButton);
        buttonPanel.add(clearButton);
        
        // Add components to main panel
        mainPanel.add(new JLabel("Database Connection Demo", JLabel.CENTER), BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add action listeners
        connectButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                connectToDatabase();
            }
        });
        
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                outputArea.setText("");
            }
        });
        
        setContentPane(mainPanel);
    }
    
    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }
    
    private void connectToDatabase() {
        outputArea.append("Attempting to connect to database...\n");
        
        // Database connection parameters
        String url = "jdbc:mysql://localhost:3306/mydb";
        String user = "root";
        String password = "password";
        
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            outputArea.append("Loading JDBC driver...\n");
            Class.forName("com.mysql.cj.jdbc.Driver");
            outputArea.append("JDBC driver loaded successfully.\n");
            
            outputArea.append("Establishing connection to database...\n");
            conn = DriverManager.getConnection(url, user, password);
            outputArea.append("Connection established successfully.\n");
            
            outputArea.append("Preparing SQL statement...\n");
            stmt = conn.prepareStatement("SELECT * FROM users WHERE id = ?");
            stmt.setInt(1, 1);
            
            outputArea.append("Executing query...\n");
            rs = stmt.executeQuery();
            
            outputArea.append("Processing results...\n");
            boolean hasResults = false;
            while (rs.next()) {
                hasResults = true;
                int id = rs.getInt("id");
                String name = rs.getString("name");
                outputArea.append(String.format("ID: %d, Name: %s%n", id, name));
            }
            
            if (!hasResults) {
                outputArea.append("No user found with ID = 1\n");
            }
            
        } catch (ClassNotFoundException e) {
            outputArea.append("ERROR: JDBC driver not found\n");
            outputArea.append("Please make sure you have the MySQL JDBC driver in your classpath.\n");
            outputArea.append("You can download it from: https://dev.mysql.com/downloads/connector/j/\n");
        } catch (SQLException e) {
            outputArea.append("ERROR: Database error occurred\n");
            outputArea.append("SQL State: " + e.getSQLState() + "\n");
            outputArea.append("Error Code: " + e.getErrorCode() + "\n");
            outputArea.append("Message: " + e.getMessage() + "\n");
            
            // Provide specific guidance based on common error codes
            if (e.getErrorCode() == 1045) {
                outputArea.append("This appears to be an authentication failure.\n");
                outputArea.append("Please check your username and password.\n");
            } else if (e.getErrorCode() == 1049) {
                outputArea.append("The specified database does not exist.\n");
                outputArea.append("Please make sure the database 'mydb' exists.\n");
            } else if (e.getErrorCode() == 0) {
                outputArea.append("Cannot connect to the database server.\n");
                outputArea.append("Please make sure your MySQL server is running.\n");
            }
        } catch (Exception e) {
            outputArea.append("ERROR: Unexpected error occurred\n");
            outputArea.append("Message: " + e.getMessage() + "\n");
        } finally {
            outputArea.append("Closing resources...\n");
            // Close resources in reverse order of creation
            if (rs != null) {
                try {
                    rs.close();
                    outputArea.append("ResultSet closed successfully.\n");
                } catch (SQLException e) {
                    outputArea.append("ERROR: Failed to close ResultSet\n");
                }
            }
            
            if (stmt != null) {
                try {
                    stmt.close();
                    outputArea.append("Statement closed successfully.\n");
                } catch (SQLException e) {
                    outputArea.append("ERROR: Failed to close Statement\n");
                }
            }
            
            if (conn != null) {
                try {
                    conn.close();
                    outputArea.append("Database connection closed successfully.\n");
                } catch (SQLException e) {
                    outputArea.append("ERROR: Failed to close Connection\n");
                }
            }
            
            outputArea.append("Database operation completed.\n");
            outputArea.append("--------------------------------------------------\n");
        }
    }

    public static void main(String[] args) {
        // Use the event dispatch thread for UI operations
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new DatabaseConnectionApp();
            }
        });
    }
}

