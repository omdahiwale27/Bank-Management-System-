import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import java.sql.*;

public class SignupThree extends JFrame implements ActionListener {

    JRadioButton savings, current, fixed, recurring;
    JCheckBox atm, internet, mobile, email, cheque, estmt, declaration;
    JButton submit, cancel;
    String formNo;
    JLabel cardLabel, pinLabel;

    SignupThree(String formNo) {
        this.formNo = formNo;

        setTitle("NEW ACCOUNT APPLICATION - PAGE 3");
        setLayout(null);

        JLabel formNoLabel = new JLabel("APPLICATION FORM NO. " + formNo);
        formNoLabel.setFont(new Font("Raleway", Font.BOLD, 30));
        formNoLabel.setBounds(180, 20, 600, 40);
        add(formNoLabel);

        JLabel accountDetails = new JLabel("Page 3: Account Details");
        accountDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        accountDetails.setBounds(290, 70, 400, 30);
        add(accountDetails);

        JLabel accType = new JLabel("Account Type:");
        accType.setFont(new Font("Raleway", Font.PLAIN, 18));
        accType.setBounds(100, 120, 200, 30);
        add(accType);

        savings = new JRadioButton("Saving Account");
        savings.setBounds(100, 160, 150, 30);
        savings.setBackground(Color.WHITE);
        add(savings);

        fixed = new JRadioButton("Fixed Deposit Account");
        fixed.setBounds(300, 160, 200, 30);
        fixed.setBackground(Color.WHITE);
        add(fixed);

        current = new JRadioButton("Current Account");
        current.setBounds(100, 200, 150, 30);
        current.setBackground(Color.WHITE);
        add(current);

        recurring = new JRadioButton("Recurring Deposit Account");
        recurring.setBounds(300, 200, 250, 30);
        recurring.setBackground(Color.WHITE);
        add(recurring);

        ButtonGroup accGroup = new ButtonGroup();
        accGroup.add(savings);
        accGroup.add(fixed);
        accGroup.add(current);
        accGroup.add(recurring);

        JLabel cardText = new JLabel("Card Number:");
        cardText.setFont(new Font("Raleway", Font.PLAIN, 18));
        cardText.setBounds(100, 260, 200, 30);
        add(cardText);

        cardLabel = new JLabel("XXXX-XXXX-XXXX-XXXX");
        cardLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        cardLabel.setBounds(300, 260, 300, 30);
        add(cardLabel);

        JLabel pinText = new JLabel("PIN:");
        pinText.setFont(new Font("Raleway", Font.PLAIN, 18));
        pinText.setBounds(100, 310, 200, 30);
        add(pinText);

        pinLabel = new JLabel("XXXX");
        pinLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        pinLabel.setBounds(300, 310, 100, 30);
        add(pinLabel);

        JLabel services = new JLabel("Services Required:");
        services.setFont(new Font("Raleway", Font.PLAIN, 18));
        services.setBounds(100, 360, 200, 30);
        add(services);

        atm = new JCheckBox("ATM CARD");
        atm.setBackground(Color.WHITE);
        atm.setBounds(100, 400, 150, 30);
        add(atm);

        internet = new JCheckBox("Internet Banking");
        internet.setBackground(Color.WHITE);
        internet.setBounds(300, 400, 200, 30);
        add(internet);

        mobile = new JCheckBox("Mobile Banking");
        mobile.setBackground(Color.WHITE);
        mobile.setBounds(100, 440, 150, 30);
        add(mobile);

        email = new JCheckBox("EMAIL & SMS Alerts");
        email.setBackground(Color.WHITE);
        email.setBounds(300, 440, 200, 30);
        add(email);

        cheque = new JCheckBox("Cheque Book");
        cheque.setBackground(Color.WHITE);
        cheque.setBounds(100, 480, 150, 30);
        add(cheque);

        estmt = new JCheckBox("E-Statement");
        estmt.setBackground(Color.WHITE);
        estmt.setBounds(300, 480, 150, 30);
        add(estmt);

        declaration = new JCheckBox("I hereby declare that the above entered details are correct to the best of my knowledge.");
        declaration.setBackground(Color.WHITE);
        declaration.setBounds(100, 530, 600, 30);
        add(declaration);

        submit = new JButton("Submit");
        submit.setBounds(250, 580, 100, 30);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(400, 580, 100, 30);
        cancel.addActionListener(this);
        add(cancel);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 720);
        setLocation(350, 10);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String accountType = null;
            if (savings.isSelected()) accountType = "Saving Account";
            else if (fixed.isSelected()) accountType = "Fixed Deposit Account";
            else if (current.isSelected()) accountType = "Current Account";
            else if (recurring.isSelected()) accountType = "Recurring Deposit Account";

            if (accountType == null || !declaration.isSelected()) {
                JOptionPane.showMessageDialog(null, "Please select account type and agree to the declaration.");
                return;
            }

            // Generate card number and pin
            Random rand = new Random();
            long cardNum = (Math.abs(rand.nextLong()) % 90000L) + 10000L;
            String cardNumber = Long.toString(cardNum);

            int pin = (rand.nextInt(9000) + 1000);
            String pinNumber = String.valueOf(pin);

            String services = "";
            if (atm.isSelected()) services += "ATM CARD, ";
            if (internet.isSelected()) services += "Internet Banking, ";
            if (mobile.isSelected()) services += "Mobile Banking, ";
            if (email.isSelected()) services += "Email Alerts, ";
            if (cheque.isSelected()) services += "Cheque Book, ";
            if (estmt.isSelected()) services += "E-Statement, ";

            if (!services.equals("")) {
                services = services.substring(0, services.length() - 2); // Remove last comma and space
            }

            try {
                Conn c = new Conn();

                // Insert into signupthree
                // String query1 = "INSERT INTO signupthree VALUES('" + formNo + "','" + accountType + "','" + cardNumber + "','" + pinNumber + "','" + services + "')";
                // c.s.executeUpdate(query1);

               

                // Insert into login
               // String query2 = "INSERT INTO login VALUES('" + formNo + "','" + cardNumber + "','" + pinNumber + "')";
                

               String query2 = "INSERT INTO login (formno, card_number, pin) VALUES('" + formNo + "','" + cardNumber + "','" + pinNumber + "')";
c.s.executeUpdate(query2);

System.out.println("Inserted into login: " + cardNumber + ", " + pinNumber);



                JOptionPane.showMessageDialog(null,
                    "Account Created Successfully\nCard Number: " + cardNumber + "\nPIN: " + pinNumber);

                setVisible(false);
                new Login();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage());
            }

        } else if (ae.getSource() == cancel) {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new SignupThree("1234");
    }
}
