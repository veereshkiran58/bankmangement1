package bank.magagement.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class Fastcash extends JFrame implements ActionListener {
    JButton rs500, rs1000, rs2000, rs5000, rs10000, back;
    String pinnumber;

    Fastcash(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("SELECT WITHDRAWAL AMOUNT");
        text.setBounds(200, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        // Fast Cash Buttons
        rs500 = new JButton("Rs 500");
        rs500.setBounds(170, 415, 150, 30);
        rs500.addActionListener(this);
        image.add(rs500);

        rs1000 = new JButton("Rs 1000");
        rs1000.setBounds(355, 415, 150, 30);
        rs1000.addActionListener(this);
        image.add(rs1000);

        rs2000 = new JButton("Rs 2000");
        rs2000.setBounds(170, 460, 150, 30);
        rs2000.addActionListener(this);
        image.add(rs2000);

        rs5000 = new JButton("Rs 5000");
        rs5000.setBounds(355, 460, 150, 30);
        rs5000.addActionListener(this);
        image.add(rs5000);

        rs10000 = new JButton("Rs 10000");
        rs10000.setBounds(170, 505, 150, 30);
        rs10000.addActionListener(this);
        image.add(rs10000);

        back = new JButton("BACK");
        back.setBounds(355, 505, 150, 30);
        back.addActionListener(this);
        image.add(back);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        } else {
            String amount = ((JButton) ae.getSource()).getText().substring(3); // Extract amount from button
            int withdrawAmount = Integer.parseInt(amount);

            try {
                com c = new com();
                ResultSet rs = c.s.executeQuery("SELECT * FROM bank WHERE pin='" + pinnumber + "'");
                int balance = 0;

                while (rs.next()) {
                    String type = rs.getString("type");
                    int amt = Integer.parseInt(rs.getString("amount"));
                    if (type.equalsIgnoreCase("Deposit")) {
                        balance += amt;
                    } else if (type.equalsIgnoreCase("Withdrawal")) {
                        balance -= amt;
                    }
                }

                if (balance < withdrawAmount) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }

                Date date = new Date();
                String query = "INSERT INTO bank (pin, date, type, amount) VALUES('" + pinnumber + "', '" + date + "', 'Withdrawal', '" + withdrawAmount + "')";
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Rs " + withdrawAmount + " Debited Successfully");
                setVisible(false);
                new Transactions(pinnumber).setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Transaction Error");
            }
        }
    }

    public static void main(String[] args) {
        new Fastcash(""); // Use a valid PIN number for testing
    }
}
