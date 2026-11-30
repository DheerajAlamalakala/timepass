import java.awt.event.*;  
import javax.swing.*;    
public class swingExample {  
public static void main(String[] args)
{  
    JFrame f=new JFrame("Button Example");  
    final JTextField tf=new JTextField();  
    tf.setBounds(50,50,150,30);  
    JButton b=new JButton("Click Here");  
    b.setBounds(50,150,150,30);  
    
    b.addActionListener(new ActionListener()
    {  
        public void actionPerformed(ActionEvent e)
        {  
            tf.setText("Welcome to griet.");  
        }  
    });  
    
    f.add(b);
    f.add(tf);  
    f.setSize(500,400);  
   f.setLayout(null);  
    f.setVisible(true);   
}  
}  


