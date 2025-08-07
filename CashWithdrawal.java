import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CashWithdrawal extends JFrame implements ActionListener {
    JTextField amountField;
    JButton withdrawButton, backButton;
    String cardNumber;

    CashWithdrawal(String cardNumber) {
        this.cardNumber = cardNumber;

        setTitle("Cash Withdrawal");
        setLayout(null);
        getContentPane().setBackground(Color.white);

        JLabel heading = new JLabel("Enter amount to withdraw:");
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        heading.setBounds(60, 40, 250, 30);
        add(heading);

        amountField = new JTextField();
        amountField.setFont(new Font("Arial", Font.PLAIN, 16));
        amountField.setBounds(60, 80, 250, 30);
        add(amountField);

        withdrawButton = new JButton("Withdraw");
        withdrawButton.setBounds(60, 130, 100, 30);
        withdrawButton.addActionListener(this);
        add(withdrawButton);

        backButton = new JButton("Back");
        backButton.setBounds(210, 130, 100, 30);
        backButton.addActionListener(this);
        add(backButton);

        setSize(400, 250);
        setLocation(450, 250);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == withdrawButton) {
            String amount = amountField.getText().trim();
            if (amount.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter amount.");
                return;
            }

            try {
                Conn conn = new Conn();

                // Calculate current balance
                ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE card_number = '" + cardNumber + "'");
                int balance = 0;
                while (rs.next()) {
                    String type = rs.getString("type");
                    int amt = Integer.parseInt(rs.getString("amount"));
                    balance += type.equals("Deposit") ? amt : -amt;
                }

                int withdrawAmt = Integer.parseInt(amount);
                if (withdrawAmt > balance) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance.");
                    return;
                }

                String query = "INSERT INTO bank (card_number, date, type, amount) VALUES ('" + cardNumber + "', NOW(), 'Withdraw', '" + amount + "')";
                conn.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Rs. " + amount + " Withdrawn Successfully");
                setVisible(false);
                new Transaction(cardNumber);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
            }
        } else {
            setVisible(false);
            new Transaction(cardNumber);
        }
    }

    public static void main(String[] args) {
        new CashWithdrawal("1234567890123456");
    }
}
