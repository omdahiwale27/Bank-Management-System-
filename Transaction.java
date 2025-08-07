import javax.swing.*;
import java.awt.*;

public class Transaction extends JFrame {

    JButton deposit, cashWithdrawal, fastCash, miniStatement, balanceEnquiry, exitButton;
    String cardNumber;

    // ✅ Constructor that accepts cardNumber
    public Transaction(String cardNumber) {
        this.cardNumber = cardNumber;

        setTitle("Transactions");
        setLayout(null);

        // Background image
        ImageIcon i1 = new ImageIcon("C:/Users/OM DAHIWALE/Desktop/Bank Management System/lib/atmmachine.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel background = new JLabel(i3);
        background.setBounds(0, 0, 900, 900);
        add(background);

        // Heading
        JLabel heading = new JLabel("Please select your Transaction");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBounds(250, 250, 400, 30);
        background.add(heading);

        // Initialize buttons
        deposit = new JButton("Deposit");
        cashWithdrawal = new JButton("Cash Withdrawal");
        fastCash = new JButton("Fast Cash");
        miniStatement = new JButton("Mini Statement");
        balanceEnquiry = new JButton("Balance Enquiry");
        exitButton = new JButton("Exit"); // ✅ Exit Button

        JButton[] buttons = {deposit, cashWithdrawal, fastCash, miniStatement};
        int btnWidth = 180, btnHeight = 35;
        int startX = 270, startY = 320, xGap = 200, yGap = 60;

        int k = 0;
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 2; col++) {
                JButton btn = buttons[k++];
                btn.setBounds(startX + col * xGap, startY + row * yGap, btnWidth, btnHeight);
                btn.setBackground(new Color(0, 102, 204));
                btn.setForeground(Color.WHITE);
                btn.setFont(new Font("Arial", Font.BOLD, 14));
                btn.setFocusPainted(false);
                background.add(btn);
            }
        }

        // Balance Enquiry button
        balanceEnquiry.setBounds(360, 440, 160, 35);
        balanceEnquiry.setBackground(new Color(0, 102, 204));
        balanceEnquiry.setForeground(Color.WHITE);
        balanceEnquiry.setFont(new Font("Arial", Font.BOLD, 14));
        background.add(balanceEnquiry);

        // ✅ Exit Button next to Balance Enquiry
        exitButton.setBounds(530, 440, 100, 35); // 360 + 160 + 10 = 530
        exitButton.setBackground(Color.RED);
        exitButton.setForeground(Color.WHITE);
        exitButton.setFont(new Font("Arial", Font.BOLD, 14));
        exitButton.setFocusPainted(false);
        background.add(exitButton);

        // ✅ Add action listeners that pass cardNumber
        deposit.addActionListener(e -> {
            setVisible(false);
            new Deposit(cardNumber);
        });

        cashWithdrawal.addActionListener(e -> {
            setVisible(false);
            new CashWithdrawal(cardNumber);
        });

        fastCash.addActionListener(e -> {
            setVisible(false);
            new FastCash(cardNumber);
        });

        miniStatement.addActionListener(e -> {
            new MiniStatement(cardNumber);
        });

        balanceEnquiry.addActionListener(e -> {
            new BalanceEnquiry(cardNumber);
        });

        // ✅ Exit button redirects to Login page
        exitButton.addActionListener(e -> {
            setVisible(false);
            new Login(); // Back to Login page
        });

        // Frame setup
        setSize(900, 900);
        setLocation(300, 0);
        setVisible(true);
    }

    // For testing only
    public static void main(String[] args) {
        new Transaction("1234567890123456");
    }
}
