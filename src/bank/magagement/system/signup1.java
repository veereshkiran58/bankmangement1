    
package bank.magagement.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import com.toedter.calendar.JDateChooser;

public class signup1 extends JFrame implements ActionListener {

    long random;
    JTextField nameTextField, fnameTextField, emailTextField, addressTextField, cityTextField, stateTextField, pincodeTextField;
    JButton next;
    JRadioButton male, female, other, married, unmarried;
    JDateChooser dateChooser;

   signup1() {
        setLayout(null);
      //  ImageIcon i22 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.jpg"));
 //  Image i2=i22.getImage().getScaledInstance(100,500,Image.SCALE_DEFAULT);
  // ImageIcon i23=new ImageIcon(i2);
   //JLabel label =new JLabel(i23);
   // label .setBounds(0,0,900,900);
    //add(label);

        Random ran = new Random();
        random = Math.abs((ran.nextLong() % 9000L) + 1000L);

        JLabel formno = new JLabel("APPLICATION FORM NO. " + random);
        formno.setFont(new Font("Raleway", Font.BOLD, 38));
        formno.setBounds(140, 20, 600, 40);
        add(formno);

        JLabel personDetails = new JLabel("Page 1: Personal Details");
        personDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        personDetails.setBounds(290, 80, 400, 30);
        add(personDetails);

        // Name 
        addLabelAndTextField("Name:", 140, nameTextField = new JTextField());

        // Father's Name
        addLabelAndTextField("Father's Name:", 190, fnameTextField = new JTextField());

        // DOB
        JLabel dob = new JLabel("Date of Birth:");
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        dob.setBounds(100, 240, 200, 30);
        add(dob);
        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 240, 400, 30);
        dateChooser.setForeground(new Color(105, 105, 105));
        add(dateChooser);

        // Gender
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        genderLabel.setBounds(100, 290, 200, 30);
        add(genderLabel);
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        male.setBounds(300, 290, 100, 30);
        female.setBounds(450, 290, 100, 30);
        male.setBackground(Color.green);
        female.setBackground(Color.WHITE);
        add(male);
        add(female);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        // Email
        addLabelAndTextField("Email Address:", 340, emailTextField = new JTextField());

        // Marital Status
        JLabel maritalLabel = new JLabel("Marital Status:");
        maritalLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        maritalLabel.setBounds(100, 390, 200, 30);
        add(maritalLabel);
        married = new JRadioButton("Married");
        unmarried = new JRadioButton("Unmarried");
        other = new JRadioButton("Other");
        married.setBounds(300, 390, 100, 30);
        unmarried.setBounds(450, 390, 100, 30);
        other.setBounds(600, 390, 100, 30);
        married.setBackground(Color.WHITE);
        unmarried.setBackground(Color.WHITE);
        other.setBackground(Color.WHITE);
        add(married);
        add(unmarried);
        add(other);
        ButtonGroup maritalGroup = new ButtonGroup();
        maritalGroup.add(married);
        maritalGroup.add(unmarried);
        maritalGroup.add(other);

        // Address, City, State, Pincode
        addLabelAndTextField("Address:", 440, addressTextField = new JTextField());
        addLabelAndTextField("City:", 490, cityTextField = new JTextField());
        addLabelAndTextField("State:", 540, stateTextField = new JTextField());
        addLabelAndTextField("Pincode:", 590, pincodeTextField = new JTextField());

        // Next button
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 800);
        setLocation(350, 10);
        setVisible(true);
    }

    private void addLabelAndTextField(String label, int y, JTextField textField) {
        JLabel jLabel = new JLabel(label);
        jLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        jLabel.setBounds(100, y, 200, 30);
        add(jLabel);
        textField.setFont(new Font("Raleway", Font.BOLD, 14));
        textField.setBounds(300, y, 400, 30);
        add(textField);
    }

    public void actionPerformed(ActionEvent ae) {
        String formno = "" + random;
        String name = nameTextField.getText();
        String fname = fnameTextField.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();

        String gender = male.isSelected() ? "Male" : (female.isSelected() ? "Female" : null);
        String email = emailTextField.getText();

        String marital = married.isSelected() ? "Married" :
                         unmarried.isSelected() ? "Unmarried" :
                         other.isSelected() ? "Other" : null;

        String address = addressTextField.getText();
        String city = cityTextField.getText();
        String state = stateTextField.getText();
        String pincode = pincodeTextField.getText();

        try {
            if (name.equals("")) {
                JOptionPane.showMessageDialog(null, "Name is required");
            }else if(fname.equals("")){
                      JOptionPane.showMessageDialog(null, "Father name is required");

            } else if(dob.equals("")){
                              
                           JOptionPane.showMessageDialog(null, "Date Birth is required");  

            } else {
                com c = new com();
                String query = "INSERT INTO signup VALUES('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + gender + "','" + email + "','" + address + "','" + marital + "','" + state + "','" + pincode + "','" + city + "')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Data submitted successfully!");

                // Uncomment below to move to next form screen:
                 setVisible(false);
                new Signup2(formno).setVisible(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new signup1();
    }
}
