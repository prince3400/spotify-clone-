import javax.swing.*;
import java.awt.*;

public class LoginPageWithImage extends JFrame {

    public LoginPageWithImage() {
        setTitle("Music App Login");
        setSize(800, 600); // Increased height to accommodate components
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Load and scale the background image
        ImageIcon rawIcon = new ImageIcon("music.jpeg");
        Image scaledImage = rawIcon.getImage().getScaledInstance(800, 600, Image.SCALE_SMOOTH);
        ImageIcon backgroundIcon = new ImageIcon(scaledImage);
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, 800, 600); // Updated bounds

        // Create Layered Pane
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(800, 600)); // Match frame

        // Components (repositioned slightly lower to match height)
        JLabel titleLabel = new JLabel("Welcome to Music App");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(250, 40, 400, 40);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setForeground(Color.WHITE);
        userLabel.setBounds(200, 180, 100, 30);

        JTextField userField = new JTextField();
        userField.setBounds(300, 180, 250, 30);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(Color.WHITE);
        passLabel.setBounds(200, 230, 100, 30);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(300, 230, 250, 30);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(340, 300, 120, 40);
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.BLACK);
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));

        loginButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.equals("user") && password.equals("2025")) {
                dispose();
                new QueryPage(); // Proceed to second page
            } else {
                JOptionPane.showMessageDialog(this, "Wrong username or password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Add components to layered pane
        layeredPane.add(backgroundLabel, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(titleLabel, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(userLabel, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(userField, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(passLabel, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(passField, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(loginButton, JLayeredPane.PALETTE_LAYER);

        setContentPane(layeredPane);
        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginPageWithImage();
    }
}
