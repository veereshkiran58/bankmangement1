package bank.magagement.system;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import java.sql.*;

public class Signup3 extends JFrame implements ActionListener {

    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit, cancel;
    String formno;

    Signup3(String formno) {
        this.formno = formno;

        setLayout(null);

        JLabel l1 = new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(280, 40, 400, 40);
        add(l1);

        JLabel type = new JLabel("Account type");
        type.setFont(new Font("Raleway", Font.BOLD, 22));
        type.setBounds(100, 140, 200, 30);
        add(type);

        r1 = new JRadioButton("Saving Account");
        r2 = new JRadioButton("Fixed Deposit Account");
        r3 = new JRadioButton("Current Account");
        r4 = new JRadioButton("Recurring Deposit");

        JRadioButton[] radios = { r1, r2, r3, r4 };
        int y = 180;
        for (int i = 0; i < radios.length; i++) {
            radios[i].setFont(new Font("Raleway", Font.BOLD, 16));
            radios[i].setBackground(Color.WHITE);
            radios[i].setBounds(100 + (i % 2) * 250, y + (i / 2) * 40, 250, 20);
            add(radios[i]);
        }

        ButtonGroup groupaccount = new ButtonGroup();
        for (JRadioButton rb : radios) groupaccount.add(rb);

        JLabel card = new JLabel("Card Number");
        card.setFont(new Font("Raleway", Font.BOLD, 22));
        card.setBounds(100, 300, 200, 30);
        add(card);

        JLabel number = new JLabel("XXXX-XXXX-XXXX-4184");
        number.setFont(new Font("Raleway", Font.BOLD, 22));
        number.setBounds(330, 300, 300, 30);
        add(number);

        JLabel carddetails = new JLabel("Your 16 Digit Card Number");
        carddetails.setFont(new Font("Raleway", Font.BOLD, 12));
        carddetails.setBounds(100, 330, 300, 20);
        add(carddetails);

        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        pin.setBounds(100, 370, 200, 30);
        add(pin);

        JLabel pnumber = new JLabel("XXXX");
        pnumber.setFont(new Font("Raleway", Font.BOLD, 22));
        pnumber.setBounds(330, 370, 300, 30);
        add(pnumber);

        JLabel pindetails = new JLabel("Your 4 Digit Password");
        pindetails.setFont(new Font("Raleway", Font.BOLD, 12));
        pindetails.setBounds(100, 400, 300, 20);
        add(pindetails);

        JLabel services = new JLabel("Services Required:");
        services.setFont(new Font("Raleway", Font.BOLD, 20));
        services.setBounds(100, 450, 200, 30);
        add(services);

        c1 = new JCheckBox("ATM CARD");
        c2 = new JCheckBox("Internet Banking");
        c3 = new JCheckBox("Mobile Banking");
        c4 = new JCheckBox("EMAIL & SMS Alerts");
        c5 = new JCheckBox("Cheque Book");
        c6 = new JCheckBox("E Statement");
        c7 = new JCheckBox("I hereby declare that the above entered details are correct to the best of my knowledge");

        JCheckBox[] checks = { c1, c2, c3, c4, c5, c6 };
        y = 500;
        for (int i = 0; i < checks.length; i++) {
            checks[i].setBackground(Color.WHITE);
            checks[i].setFont(new Font("Raleway", Font.BOLD, 16));
            checks[i].setBounds(100 + (i % 2) * 250, y + (i / 2) * 50, 250, 30);
            add(checks[i]);
        }

        c7.setFont(new Font("Raleway", Font.BOLD, 12));
        c7.setBackground(Color.WHITE);
        c7.setBounds(100, 680, 600, 30);
        add(c7);

        submit = new JButton("Submit");
        submit.setFont(new Font("Raleway", Font.BOLD, 14));
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setBounds(250, 720, 100, 30);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setFont(new Font("Raleway", Font.BOLD, 14));
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(420, 720, 100, 30);
        cancel.addActionListener(this);
        add(cancel);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 820);
        setLocation(350, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String accountType = null;
            if (r1.isSelected()) accountType = "Saving Account";
            else if (r2.isSelected()) accountType = "Fixed Deposit Account";
            else if (r3.isSelected()) accountType = "Current Account";
            else if (r4.isSelected()) accountType = "Recurring Deposit";

            Random random = new Random();
            String cardnumber = "" + Math.abs(random.nextLong() % 90000000L + 5040936000000000L);
            String pinnumber = "" + Math.abs(random.nextLong() % 9000L + 1000L);

            StringBuilder facilityBuilder = new StringBuilder();
            if (c1.isSelected()) facilityBuilder.append("ATM Card, ");
            if (c2.isSelected()) facilityBuilder.append("Internet Banking, ");
            if (c3.isSelected()) facilityBuilder.append("Mobile Banking, ");
            if (c4.isSelected()) facilityBuilder.append("EMAIL & SMS Alerts, ");
            if (c5.isSelected()) facilityBuilder.append("Cheque Book, ");
            if (c6.isSelected()) facilityBuilder.append("E Statement, ");
            String facility = facilityBuilder.toString();
            if (!facility.isEmpty()) {
                facility = facility.substring(0, facility.length() - 2); // remove trailing comma
            }

            try {
                if (accountType == null) {
                    JOptionPane.showMessageDialog(null, "Account type is required");
                    return;
                }

                if (!c7.isSelected()) {
                    JOptionPane.showMessageDialog(null, "Please confirm the declaration");
                    return;
                }

                com con = new com();
                String query = "INSERT INTO signup3 VALUES('" + formno + "', '" + accountType + "', '" + cardnumber + "', '" + pinnumber + "', '" + facility + "')";
               String query1 = "INSERT INTO login VALUES('" + formno + "', '" + cardnumber + "','"+ pinnumber +"')";
                System.out.println("Executing query: " + query); 
System.out.println("Executing query: " + query1);// Debugging line
                con.s.executeUpdate(query);
con.s.executeUpdate(query1);
                JOptionPane.showMessageDialog(null, "Card Number: " + cardnumber + "\nPIN: " + pinnumber);
                setVisible(false);
                new Deposite(pinnumber).setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == cancel) {
            setVisible(false);
       
                new Login().setVisible(true);}
    }

    public static void main(String args[]) {
        new Signup3("");
    }
}
