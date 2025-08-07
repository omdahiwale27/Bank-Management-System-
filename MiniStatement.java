import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame {
    MiniStatement(String cardNumber) {
        setTitle("Mini Statement");
        setLayout(new BorderLayout());

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(area), BorderLayout.CENTER);

        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery(
                "SELECT * FROM bank WHERE card_number = '" + cardNumber + "' ORDER BY date DESC LIMIT 5");

            area.append("Date\t\tType\tAmount\n");
            area.append("----------------------------------------\n");
            while (rs.next()) {
                area.append(rs.getString("date") + "\t" + rs.getString("type") + "\t" + rs.getString("amount") + "\n");
            }
        } catch (Exception e) {
            area.setText("Error loading transactions: " + e.getMessage());
        }

        setSize(500, 300);
        setLocation(450, 250);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement("1234567890123456");
    }
}
