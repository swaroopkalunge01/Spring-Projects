package Java_Kunal.simpleprograms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ClassConstructorDemo extends JFrame {
    private JTextArea outputArea;
    private JButton createButton;
    private JButton copyButton;
    private JButton clearButton;
    
    // Declare student objects
    private ClassConstructor s1;
    private ClassConstructor s2;

    public ClassConstructorDemo() {
        setTitle("Constructor Demonstration");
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
        createButton = new JButton("Create Student");
        copyButton = new JButton("Copy Student");
        clearButton = new JButton("Clear Output");
        
        // Style buttons
        styleButton(createButton, new Color(70, 130, 180));
        styleButton(copyButton, new Color(50, 150, 100));
        styleButton(clearButton, new Color(220, 20, 60));
        
        buttonPanel.add(createButton);
        buttonPanel.add(copyButton);
        buttonPanel.add(clearButton);
        
        // Add components to main panel
        mainPanel.add(new JLabel("Constructor Demonstration", JLabel.CENTER), BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add action listeners
        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createStudent();
            }
        });
        
        copyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                copyStudent();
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
    
    private void createStudent() {
        outputArea.append("Creating a new student with parameterized constructor...\n");
        
        // Create a student using parameterized constructor
        s1 = new ClassConstructor(101, "John Doe");
        outputArea.append("Student created successfully:\n");
        s1.display(outputArea);
        outputArea.append("\n");
        
        outputArea.append("Memory address of s1: " + System.identityHashCode(s1) + "\n");
        outputArea.append("--------------------------------------------------\n");
    }
    
    private void copyStudent() {
        if (s1 == null) {
            outputArea.append("Please create a student first before copying.\n");
            outputArea.append("--------------------------------------------------\n");
            return;
        }
        
        outputArea.append("Creating a copy of student using copy constructor...\n");
        
        // Create a copy using copy constructor
        s2 = new ClassConstructor(s1);
        outputArea.append("Student copied successfully:\n");
        s2.display(outputArea);
        outputArea.append("\n");
        
        outputArea.append("Memory address of s2: " + System.identityHashCode(s2) + "\n");
        
        // Demonstrate that they are different objects
        outputArea.append("Are s1 and s2 the same object? " + (s1 == s2) + "\n");
        outputArea.append("Do s1 and s2 have the same content? " + s1.equals(s2) + "\n");
        
        // Modify the copy to show they are independent
        outputArea.append("\nModifying the copy (s2)...\n");
        s2.setId(202);
        s2.setName("Jane Smith");
        
        outputArea.append("After modification:\n");
        outputArea.append("s1: ");
        s1.display(outputArea);
        outputArea.append("s2: ");
        s2.display(outputArea);
        
        outputArea.append("--------------------------------------------------\n");
    }

    public static void main(String[] args) {
        // Use the event dispatch thread for UI operations
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ClassConstructorDemo();
            }
        });
    }
}

class ClassConstructor {
    private int id;
    private String name;
    
    // Parameterized constructor
    ClassConstructor(int i, String n) {
        id = i;
        name = n;
    }
    
    // Copy constructor
    ClassConstructor(ClassConstructor s) {
        id = s.id;
        name = s.name;
    }
    
    // Default constructor
    ClassConstructor() {
        id = 0;
        name = "Unknown";
    }
    
    // Getter and setter methods
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    // Display method
    void display(JTextArea outputArea) {
        outputArea.append("ID: " + id + ", Name: " + name + "\n");
    }
    
    // Equals method to compare content
    public boolean equals(ClassConstructor other) {
        if (this == other) return true;
        if (other == null) return false;
        return this.id == other.id && this.name.equals(other.name);
    }
    
    // toString method
    @Override
    public String toString() {
        return "ClassConstructor [id=" + id + ", name=" + name + "]";
    }
}
