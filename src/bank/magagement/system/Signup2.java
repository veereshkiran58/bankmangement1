package bank.magagement.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Signup2 extends JFrame implements ActionListener {

   
    JTextField aadhar,pan;
    JButton next;
    JRadioButton sno, syes, eyes, eno;
   JComboBox Religion,category,income,education,occupation;
   String formno;
    Signup2( String formno) {
        this.formno=formno;
        setLayout(null);

        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");

        JLabel additionDetails = new JLabel("PAGE 2: Additional Details");
        additionDetails.setFont(new Font("Raleway", Font.BOLD, 38));
        additionDetails.setBounds(290, 80, 400, 30);
        add(additionDetails);

        //JLabel persondetails = new JLabel("Page 1: Personal Details");
        //persondetails.setFont(new Font("Raleway", Font.BOLD, 22));
        //persondetails.setBounds(290, 80, 400, 30);
        //add(persondetails);

        JLabel name = new JLabel("Religion:");
        name.setFont(new Font("Raleway", Font.BOLD, 20));
        name.setBounds(100, 140, 100, 30);
        add(name);
        String valReligion[]={"Hindu","Muslim","Sikh","Christan","Other"};
 Religion=new JComboBox(valReligion);
Religion.setBounds(300, 140, 400, 30);
Religion.setBackground(Color.WHITE);
    add(Religion);

        //nameTextField = new JTextField();
       // nameTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        //nameTextField.setBounds(300, 140, 400, 30);
        //add(nameTextField);

        JLabel fname = new JLabel("Category:");
        fname.setFont(new Font("Raleway", Font.BOLD, 20));
        fname.setBounds(100, 190, 200, 30);
        add(fname);

        String valcategory[]={"General","OBC","Sikh","SC","SC","Other"};
 category=new JComboBox(valcategory);
         category.setBounds(300, 190, 400, 30);
         category.setBackground(Color.WHITE);
        add(category);

        JLabel dob = new JLabel("Income:");
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        dob.setBounds(100, 240, 200, 30);
        add(dob);
        
        String incomecategory[]={"NULL","<1,50,000","<2,5000","<5,00,000","10,00,000","Other"};
 income=new JComboBox(incomecategory);
         income.setBounds(300, 240, 400, 30);
        income.setBackground(Color.WHITE);
        add(income);


        JLabel gender = new JLabel("Education:");
        gender.setFont(new Font("Raleway", Font.BOLD, 20));
        gender.setBounds(100, 290, 200, 30);
        add(gender);

       String educationvalues[]={"Non Graduation","Graduate","post Graduate","Doctrate","Other"};
 education=new JComboBox(educationvalues);
         education.setBounds(300, 315, 400, 30);
        education.setBackground(Color.WHITE);
        add(education);

        

        JLabel email = new JLabel("Qualifictaion:");
        email.setFont(new Font("Raleway", Font.BOLD, 20));
        email.setBounds(100, 315, 200, 30);
        add(email);

        
        JLabel martial = new JLabel("Occupation:");
        martial.setFont(new Font("Raleway", Font.BOLD, 20));
        martial.setBounds(100, 390, 200, 30);
        add(martial);
          
        String occupationvalue[]={"Salaried","self Employed","Bussiness","Student","Retired","Other"};
 occupation=new JComboBox(occupationvalue);
         occupation.setBounds(300, 390, 400, 30);
        occupation.setBackground(Color.WHITE);
        add(occupation);


        JLabel address = new JLabel("Pan Number:");
        address.setFont(new Font("Raleway", Font.BOLD, 20));
        address.setBounds(100, 440, 200, 30);
        add(address);

        pan = new JTextField();
        pan.setFont(new Font("Raleway", Font.BOLD, 14));
        pan.setBounds(300, 440, 400, 30);
        add(pan);

        JLabel city = new JLabel("Aadhar Number:");
        city.setFont(new Font("Raleway", Font.BOLD, 20));
        city.setBounds(100, 490, 200, 30);
        add(city);

        aadhar = new JTextField();
        aadhar.setFont(new Font("Raleway", Font.BOLD, 14));
        aadhar.setBounds(300, 490, 400, 30);
        add(aadhar);

        JLabel state = new JLabel("Seiner citizen:");
        state.setFont(new Font("Raleway", Font.BOLD, 20));
        state.setBounds(100, 540, 200, 30);
        add(state);

        syes = new JRadioButton("Yes");
        syes.setBounds(300, 540, 100, 30);
        syes.setBackground(Color.white);
        add(syes);
        
        sno = new JRadioButton("No");
        sno.setBounds(450, 540, 100, 30);
        sno.setBackground(Color.white);
        add(sno);
        
        ButtonGroup maritalGroup = new ButtonGroup();
        maritalGroup.add(syes);
        maritalGroup.add(sno);
       

        JLabel pincode = new JLabel("Existing Account:");
        pincode.setFont(new Font("Raleway", Font.BOLD, 20));
        pincode.setBounds(100, 590, 200, 30);
        add(pincode);

          eyes = new JRadioButton("Yes");
        eyes.setBounds(300, 590, 100, 30);
        eyes.setBackground(Color.white);
        add(eyes);
        
        eno = new JRadioButton("No");
        eno.setBounds(450, 590, 100, 30);
        eno.setBackground(Color.white);
        add(eno);
        
        ButtonGroup emaritalGroup = new ButtonGroup();
        emaritalGroup.add(eyes);
        emaritalGroup.add(eno);
       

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

    public void actionPerformed(ActionEvent ae){
        String sReligion = (String)Religion.getSelectedItem();
        String scategory =  (String)category.getSelectedItem();
         String sincome =  (String)income.getSelectedItem();
        String seducation =  (String)education.getSelectedItem();
        String soccupation =  (String)occupation.getSelectedItem();
         String seniorcitizen=null;
        if (syes.isSelected()){
            seniorcitizen = "yes";
        }
        else if (sno.isSelected()){ seniorcitizen = "no";
        }
      
        String existingaccount = null;
        if (eyes.isSelected()){ existingaccount = "Yes";
        }
        else if (eno.isSelected()){ existingaccount = "No";
        }
        String span = pan.getText();
        String saadhar= aadhar.getText();
       // String state = stateTextField.getText();
        //String pincode = picodeTextField.getText();

        try {
            
                com c = new com();
                String query = "INSERT INTO signup2 VALUES('" + formno + "','" + sReligion + "','" + scategory + "','" + sincome + "','" + seducation + "','" + soccupation + "','" + span + "','" + saadhar + "','" + seniorcitizen + "','" + existingaccount + "')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Data submitted successfully!");
                 setVisible(false);
           new Signup3(formno).setVisible(true);
                // move to next screen here if needed
       } catch (Exception e) {
           System.out.println(e);
        }
    }

    public static void main(String[] args) {
        new Signup2("");
    }
}

