import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.HashMap;

public class Login extends JFrame implements ActionListener {
    JTextField cardField;
    JPasswordField pinField;
    JButton loginButton, clearButton, signupButton;

    // Track failed login attempts per card
    HashMap<String, Integer> loginAttempts = new HashMap<>();

    Login() {
        setTitle("ATM Login");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel title = new JLabel("Welcome to ATM");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(180, 40, 250, 40);
        add(title);

        JLabel cardLabel = new JLabel("Card Number:");
        cardLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        cardLabel.setBounds(100, 100, 150, 30);
        add(cardLabel);

        cardField = new JTextField();
        cardField.setBounds(230, 100, 200, 30);
        add(cardField);

        JLabel pinLabel = new JLabel("PIN:");
        pinLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        pinLabel.setBounds(100, 150, 150, 30);
        add(pinLabel);

        pinField = new JPasswordField();
        pinField.setBounds(230, 150, 200, 30);
        add(pinField);

        loginButton = new JButton("Login");
        loginButton.setBounds(120, 220, 80, 30);
        loginButton.addActionListener(this);
        add(loginButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(220, 220, 80, 30);
        clearButton.addActionListener(this);
        add(clearButton);

        signupButton = new JButton("Sign Up");
        signupButton.setBounds(320, 220, 100, 30);
        signupButton.addActionListener(this);
        add(signupButton);

        setSize(500, 350);
        setLocation(450, 200);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == clearButton) {
            cardField.setText("");
            pinField.setText("");
        } else if (ae.getSource() == loginButton) {
            String card = cardField.getText().trim();
            String pin = new String(pinField.getPassword()).trim();

            if (card.equals("") || pin.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter Card Number and PIN.");
                return;
            }

            // Check if this card is already blocked
            if (loginAttempts.containsKey(card) && loginAttempts.get(card) >= 3) {
                JOptionPane.showMessageDialog(null, "Too many failed attempts. Login blocked.");
                return;
            }

            try {
                Conn conn = new Conn();
                String query = "SELECT * FROM login WHERE card_number = '" + card + "' AND pin = '" + pin + "'";
                ResultSet rs = conn.s.executeQuery(query);

                if (rs.next()) {
                    loginAttempts.remove(card); // Reset attempts on success
                    setVisible(false);
                    new Transaction(card); // Pass card number
                } else {
                    // Increase failed attempt count
                    int attempts = loginAttempts.getOrDefault(card, 0) + 1;
                    loginAttempts.put(card, attempts);

                    if (attempts >= 3) {
                        JOptionPane.showMessageDialog(null, "Too many failed attempts. Login blocked.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN. Attempts left: " + (3 - attempts));
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database error");
            }
        } else if (ae.getSource() == signupButton) {
            setVisible(false);
            new SignupOne(); // ✅ Launch the SignupOne page
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
