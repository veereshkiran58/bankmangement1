
import javax.swing.*; 
import java.awt.*; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
public class ButtonEventHandlingDemo extends JFrame implements ActionListener { 
private JButton alphaButton; 
private JButton betaButton; 
public ButtonEventHandlingDemo() { 
setTitle("Button Event Handling Demo"); 
setSize(300, 200); 
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
setLocationRelativeTo(null); 
// Creating buttons 
alphaButton = new JButton("Alpha"); 
betaButton = new JButton("Beta"); 
// Adding action listeners to buttons 
alphaButton.addActionListener(this); 
betaButton.addActionListener(this); 
// Setting layout 
setLayout(new FlowLayout()); 
// Adding buttons to the frame 
add(alphaButton); 
add(betaButton); 
} 
// ActionPerformed method to handle button clicks 
@Override 
public void actionPerformed(ActionEvent e) { 
if (e.getSource() == alphaButton) { 
JOptionPane.showMessageDialog(this, "Alpha pressed"); 
} else if (e.getSource() == betaButton) { 
JOptionPane.showMessageDialog(this, "Beta pressed"); 
} 
} 
public static void main(String[] args) { 
SwingUtilities.invokeLater(() -> { 
ButtonEventHandlingDemo demo = new ButtonEventHandlingDemo(); 

}); 
} 
} 