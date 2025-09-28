
package bank.magagement.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Transactions extends JFrame implements ActionListener{
    JButton deposit,withdrawl,ministatement,pinchange,fastcash,balanceenquiery,exit;
    String pinnumber;
    Transactions(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
         Image i2= i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
         ImageIcon i3=new ImageIcon(i2);
         JLabel image=new JLabel(i3);
         image.setBounds(0,0,900,900);
         add(image);
         JLabel text=new JLabel("Please select your Transaction");
           text.setBounds(200,300,700,35);
           text.setForeground(Color.WHITE);
            text.setFont(new Font("System", Font.BOLD, 16));
          image. add(text);
          
          
           deposit=new JButton("Deposit");
        //deposit.setBackground(Color.BLACK);
        //deposit.setForeground(Color.WHITE);
        //deposit.setFont(new Font("Raleway", Font.BOLD, 14));
        deposit.setBounds(170, 415, 150, 30);
        deposit.addActionListener(this);
        add(deposit);
        
          withdrawl=new JButton("Withdrawl");
        //deposit.setBackground(Color.BLACK);
        //deposit.setForeground(Color.WHITE);
        //deposit.setFont(new Font("Raleway", Font.BOLD, 14));
        withdrawl.setBounds(355, 415, 150, 30);
        withdrawl.addActionListener(this);
        add(withdrawl);
        
         fastcash=new JButton("Fast Cash");
        //deposit.setBackground(Color.BLACK);
        //deposit.setForeground(Color.WHITE);
        //deposit.setFont(new Font("Raleway", Font.BOLD, 14));
        fastcash.setBounds(170, 450, 150, 30);
        fastcash.addActionListener(this);
        add(fastcash);
        
          
         ministatement=new JButton("Mini Statement");
        //deposit.setBackground(Color.BLACK);
        //deposit.setForeground(Color.WHITE);
        //deposit.setFont(new Font("Raleway", Font.BOLD, 14));
        ministatement.setBounds(355, 450, 150, 30);
        ministatement.addActionListener(this);
        add(ministatement);
        
   
           
         pinchange=new JButton("Pinchange");
        //deposit.setBackground(Color.BLACK);
        //deposit.setForeground(Color.WHITE);
        //deposit.setFont(new Font("Raleway", Font.BOLD, 14));
        pinchange.setBounds(170, 485, 150, 30);
        pinchange.addActionListener(this);
        add(pinchange);
        
         
         balanceenquiery=new JButton("Balance Enquiery");
        //deposit.setBackground(Color.BLACK);
        //deposit.setForeground(Color.WHITE);
        //deposit.setFont(new Font("Raleway", Font.BOLD, 14));
       balanceenquiery.setBounds(355, 485, 150, 30);
        balanceenquiery.addActionListener(this);
        add(balanceenquiery);
        
        
          exit=new JButton("EXIT");
        //deposit.setBackground(Color.BLACK);
        //deposit.setForeground(Color.WHITE);
        //deposit.setFont(new Font("Raleway", Font.BOLD, 14));
       exit.setBounds(350, 520, 150, 30);
        exit.addActionListener(this);
        add(exit);
        
        
        
        //getContentPane().setBackground(Color.WHITE);
        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);

        
    }
    public void actionPerformed(ActionEvent ae){
        //Object balanceenquiry = null;
      if(ae.getSource()==exit)  {
          System.exit(0);
      }else if(ae.getSource()==deposit){
          setVisible(false);
          new Deposite(pinnumber).setVisible(true);
      }else if(ae.getSource()==withdrawl){
           setVisible(false);
          new Withdrawl(pinnumber).setVisible(true);
      }else if(ae.getSource()==fastcash){
          setVisible(false);
          new Fastcash(pinnumber).setVisible(true);
             
      }else if(ae.getSource()==pinchange){
          setVisible(false);
          new Pinchange(pinnumber).setVisible(true);
      }else if(ae.getSource()==balanceenquiery){
        setVisible(false);
          new BalanceEnquiery(pinnumber). setVisible(true);
    }else if(ae.getSource()==ministatement){
       // setVisible(false);
        new Ministatement(pinnumber).setVisible(true);
        
        
    }
    }
public static void main(String args[]) {
        new Transactions("");
}
}