import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Homepage extends JFrame {

    public Homepage() {
        setTitle("Welcome to the Homepage");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center screen

        // Use GridBagLayout for flexible layout
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // padding
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title label
        JLabel titleLabel = new JLabel("Welcome to the Homepage", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        add(titleLabel, gbc);

        // User greeting label
        JLabel userGreeting = new JLabel("Hello, User!", SwingConstants.CENTER);
        userGreeting.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridy = 1;
        add(userGreeting, gbc);

        // Buttons
        JButton viewProfileButton = new JButton("View Profile");
        JButton settingsButton = new JButton("Settings");
        JButton logoutButton = new JButton("Logout");

        gbc.gridwidth = 1;
        gbc.gridy = 2;

        gbc.gridx = 0;
        add(viewProfileButton, gbc);

        gbc.gridx = 1;
        add(settingsButton, gbc);

        gbc.gridx = 2;
        add(logoutButton, gbc);

        // Logout button action closes homepage window
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose(); // close homepage
                // TODO: open login form here if you have one
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Homepage().setVisible(true);
        });
    }
}
