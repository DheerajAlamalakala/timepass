import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class factorialSwing extends JFrame implements ActionListener {
    JTextField iTF, oTF;
    JButton B1;

        public factorialSwing() {
        setLayout(new FlowLayout());

        JLabel inputLabel = new JLabel("Enter an integer:");
        iTF = new JTextField(10);
        JLabel outputLabel = new JLabel("Factorial:");
        oTF = new JTextField(10);
        oTF.setEditable(false);
        B1 = new JButton("Compute");

        add(inputLabel);
        add(iTF);
        add(outputLabel);
        add(oTF);
        add(B1);

        B1.addActionListener(this);

        setTitle("Factorial Calculator");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int number = Integer.parseInt(iTF.getText());
            int result = factorial(number);
            oTF.setText(String.valueOf(result));
        } catch (NumberFormatException ex) {
            oTF.setText("Invalid input");
        }
    }

    public int factorial(int n) {
        if (n == 0)
            return 1;
        else
            return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        new factorialSwing();
    }
}

