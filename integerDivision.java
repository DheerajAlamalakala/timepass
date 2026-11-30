import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class integerDivision extends JFrame 
{
    private JTextField tf1, tf2, tf3;
    private JButton b1;

    public integerDivision() 
    {
        setTitle("Integer Division");
        setSize(300, 200);
       // setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Create panels to organize components
        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        JPanel resultPanel = new JPanel(new GridLayout(1, 2));

        // Initialize components
        JLabel num1Label = new JLabel("Num1:");
        tf1 = new JTextField(10);
        JLabel num2Label = new JLabel("Num2:");
        tf2 = new JTextField(10);
        b1 = new JButton("Divide");
        tf3 = new JTextField(10);
        tf3.setEditable(false); // Result field should not be editable

        // Add components to panels
        inputPanel.add(num1Label);
        inputPanel.add(tf1);
        inputPanel.add(num2Label);
        inputPanel.add(tf2);
        resultPanel.add(b1);
        resultPanel.add(tf3);

        // Add panels to frame
        setLayout(new BorderLayout());
        add(inputPanel, BorderLayout.CENTER);
        add(resultPanel, BorderLayout.SOUTH);

        // Add action listener to the Divide button
        b1.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                try 
                {
                    int num1 = Integer.parseInt(tf1.getText());
                    int num2 = Integer.parseInt(tf2.getText());

                    // Perform division
                    int result = num1 / num2;

                    // Display result
                    tf3.setText(Integer.toString(result));
                } 
                catch (NumberFormatException ex) 
                {
                    JOptionPane.showMessageDialog(integerDivision.this,
                            "Please enter valid integers for Num1 and Num2.",
                            "NumberFormatException",
                            JOptionPane.ERROR_MESSAGE);
                } 
                catch (ArithmeticException ex) 
                {
                    JOptionPane.showMessageDialog(integerDivision.this,
                            "Cannot divide by zero. Please enter a non-zero value for Num2.",
                            "ArithmeticException",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        
                new integerDivision();
            
    }
}

