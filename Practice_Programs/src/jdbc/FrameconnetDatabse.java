package jdbc;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
public class FrameconnetDatabse extends JFrame {

    private JPanel contentPane;
    private JTextField tField;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FrameconnetDatabse frame = new FrameconnetDatabse();
                frame.setLocationRelativeTo(null); // center frame on screen
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
    public FrameconnetDatabse() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 971, 649);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        tField = new JTextField();
        tField.setBounds(179, 90, 222, 44);
        contentPane.add(tField);
        tField.setColumns(10);

        JLabel imageLabel = new JLabel("");
        imageLabel.setBounds(151, 177, 507, 408);
        contentPane.add(imageLabel);

        JButton button = new JButton("Show Image");
        button.setFont(new Font("Tahoma", Font.BOLD, 18));
        button.setBounds(444, 90, 202, 44);
        contentPane.add(button);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(tField.getText());
                    ImageIcon icon = helperimage.getImageIconById(id, ConnectionProvider.getConnetion());
                    if (icon == null) {
                        JOptionPane.showMessageDialog(null, "No image found for your ID");
                    } else {
                        imageLabel.setIcon(icon);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid numeric ID");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error fetching image: " + ex.getMessage());
                }
            }
        });
    }
}