package bank.magagement.system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class Login extends JFrame implements ActionListener {
   JButton  login,sinup,clear;
   JTextField cardTextField;
   JPasswordField pinTextField;
    Login()
    {setTitle("AUTOMATIVE TELLER MACHINER");
 setLayout(null);
  
   ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
   Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
   ImageIcon i3=new ImageIcon(i2);
   JLabel label =new JLabel(i3);
    label .setBounds(70,10,100,100);
    add(label);
    
    JLabel text=new JLabel("welcome to ATM");
    text.setFont(new Font("Osward",Font.BOLD,38));
    text.setBounds(200,40,400,40);
    add(text);
    
     
    JLabel cardno =new JLabel("card No:");
    cardno.setFont(new Font("Raleway",Font.BOLD,28));
    cardno.setBounds(120,150,400,40);
    add(cardno);
    
     cardTextField=new JTextField("enter your card") ;
    cardTextField.setBounds(300,150,250,30);
    add(cardTextField);// box 
    
    JLabel pin=new JLabel("PIN");
    pin.setFont(new Font("Raleway",Font.BOLD,28));
    pin.setBounds(120,220,250,30);
    add(pin);
    
      
     pinTextField=new JPasswordField() ;
    pinTextField.setBounds(300,220,250,30);
    add(pinTextField);// box 
    
    login=new JButton("SIGN IN");
    login.setBounds(300,300,100,30);
   login.setBackground(Color.BLACK);
   login.setForeground(Color.WHITE);
   login.addActionListener(this);//BUTTON ACTION 
   add(login);//button
    
   clear=new JButton("CLEAR");
    clear.setBounds(430,300,100,30);
   clear.setBackground(Color.BLACK);
   clear.setForeground(Color.WHITE);
    clear.addActionListener(this);
   add(clear);//button
    
      sinup=new JButton("SIGN UP");
   sinup.setBounds(300,350,230,30);
   sinup.setBackground(Color.BLACK);
  sinup.setForeground(Color.WHITE);
    sinup.addActionListener(this);
    add(sinup);//button
    
    getContentPane().setBackground(Color.WHITE); //image background color
    setSize(800,480);
    setVisible(true);
    setLocation(350,200);
    
    
}
   @Override
    public void actionPerformed(ActionEvent ae){
      if(ae.getSource() == clear){  
         cardTextField.setText("");
         pinTextField.setText("");
       }
         else if(ae.getSource() == login){
             com con=new com();
             String cardnumber=cardTextField.getText();
             String pinnumber=pinTextField.getText();
             String query="select * from login  where cardnumber='"+cardnumber+"'and pinnumber='"+pinnumber+"'";
      try{
        ResultSet  rs=con.s.executeQuery(query);
          if(rs.next()){
              setVisible(false);
              new Transactions(pinnumber).setVisible(true);
          }
          else{
               JOptionPane.showMessageDialog(null, "Incorrect card Number or pin!");
          }
      }
          catch(Exception e){
              System.out.println(e);
          }
         
         } else if(ae.getSource() == sinup){
       setVisible(false);
       new signup1().setVisible(true);//linking the sinup1 
       }
         
    }
    
  public static void main(String args[]){
    new Login();
}

     public void actionperformed(ActionEvent ae) {
       System.out.println("Button clicked!");
     }
}