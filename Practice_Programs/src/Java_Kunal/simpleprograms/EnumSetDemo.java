package Java_Kunal.simpleprograms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.EnumSet;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class EnumSetDemo extends JFrame {
    private JTextArea outputArea;
    private JButton createSetButton;
    private JButton showAllButton;
    private JButton rangeButton;
    private JButton complementButton;
    private JButton clearButton;

    public EnumSetDemo() {
        setTitle("EnumSet Demonstration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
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
        createSetButton = new JButton("Create EnumSet");
        showAllButton = new JButton("Show All Elements");
        rangeButton = new JButton("Show Range");
        complementButton = new JButton("Show Complement");
        clearButton = new JButton("Clear Output");
        
        // Style buttons
        styleButton(createSetButton, new Color(70, 130, 180));
        styleButton(showAllButton, new Color(50, 150, 100));
        styleButton(rangeButton, new Color(180, 100, 150));
        styleButton(complementButton, new Color(220, 120, 60));
        styleButton(clearButton, new Color(220, 20, 60));
        
        buttonPanel.add(createSetButton);
        buttonPanel.add(showAllButton);
        buttonPanel.add(rangeButton);
        buttonPanel.add(complementButton);
        buttonPanel.add(clearButton);
        
        // Add components to main panel
        mainPanel.add(new JLabel("EnumSet Demonstration - sdk Enum Operations", JLabel.CENTER), BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add action listeners
        createSetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createEnumSet();
            }
        });
        
        showAllButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAllElements();
            }
        });
        
        rangeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showRange();
            }
        });
        
        complementButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showComplement();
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
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }
    
    private void createEnumSet() {
        outputArea.append("Creating EnumSet with specific elements...\n");
        
        // Creating a set with specific elements
        Set<sdk> s1 = EnumSet.of(sdk.QUIZ, sdk.CONTRIBUTE, sdk.LEARN, sdk.CODE);
        
        outputArea.append("Set 1: " + s1 + "\n");
        outputArea.append("Size of set: " + s1.size() + "\n");
        outputArea.append("Contains QUIZ: " + s1.contains(sdk.QUIZ) + "\n");
        outputArea.append("Contains ARTICLE: " + s1.contains(sdk.ARTICLE) + "\n");
        
        outputArea.append("--------------------------------------------------\n");
    }
    
    private void showAllElements() {
        outputArea.append("Creating EnumSet with all elements...\n");
        
        // Creating a set with all elements
        Set<sdk> allElements = EnumSet.allOf(sdk.class);
        
        outputArea.append("All elements: " + allElements + "\n");
        outputArea.append("Size: " + allElements.size() + "\n");
        
        // Iterate through all elements
        outputArea.append("\nIterating through all elements:\n");
        for (sdk element : allElements) {
            outputArea.append(" - " + element + " (ordinal: " + element.ordinal() + ")\n");
        }
        
        outputArea.append("--------------------------------------------------\n");
    }
    
    private void showRange() {
        outputArea.append("Creating EnumSet with range of elements...\n");
        
        // Creating a set with a range of elements
        Set<sdk> rangeSet = EnumSet.range(sdk.CONTRIBUTE, sdk.CODE);
        
        outputArea.append("Range from CONTRIBUTE to CODE: " + rangeSet + "\n");
        outputArea.append("Size: " + rangeSet.size() + "\n");
        
        outputArea.append("--------------------------------------------------\n");
    }
    
    private void showComplement() {
        outputArea.append("Creating EnumSet complement...\n");
        
        // Creating a set and its complement
        Set<sdk> originalSet = EnumSet.of(sdk.QUIZ, sdk.CODE);
        Set<sdk> complementSet = EnumSet.complementOf(originalSet);
        
        outputArea.append("Original set: " + originalSet + "\n");
        outputArea.append("Complement set: " + complementSet + "\n");
        outputArea.append("Size of complement: " + complementSet.size() + "\n");
        
        outputArea.append("--------------------------------------------------\n");
    }

    public static void main(String[] args) {
        // Use the event dispatch thread for UI operations
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new EnumSetDemo();
            }
        });
    }
}
// Fixed enum definition
enum sdk {
    CODE, LEARN, CONTRIBUTE, QUIZ, ARTICLE;
    
    @Override
    public String toString() {
        // Custom toString to make output more readable
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}