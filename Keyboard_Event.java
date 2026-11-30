import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Keyboard_Event 
{
    private JFrame f1;
    private JLabel hl;
    private JLabel sl;
    private JPanel p1;

    public Keyboard_Event() 
    {
        prepareGUI();
    }

    public static void main(String[] args) 
    {
            Keyboard_Event obj = new Keyboard_Event();
            obj.showKeyListenerDemo();
    }

    private void prepareGUI() {
        f1 = new JFrame("Keyboard events");
        f1.setSize(400, 400);
        f1.setLayout(new GridLayout(3, 1));

        hl = new JLabel("", JLabel.CENTER);
        sl = new JLabel("", JLabel.CENTER);
        sl.setSize(350, 100);

        p1 = new JPanel();
        p1.setLayout(new FlowLayout());

        f1.add(hl);
        f1.add(p1);
        f1.add(sl);
        f1.setVisible(true);
    }

    private JTextField textField;

    private void showKeyListenerDemo()
    {
        hl.setText("Listener in action: KeyListener");
        textField = new JTextField(10);
        textField.addKeyListener(new CustomKeyListener());

        JButton okButton = new JButton("OK");
        okButton.addActionListener(e -> sl.setText("Entered text: " + textField.getText()));

        p1.add(textField);
        p1.add(okButton);
        f1.setVisible(true);
    }

    class CustomKeyListener implements KeyListener 
    {
        @Override
        public void keyTyped(KeyEvent e)
        {
            // Optional: Handle key typed events here
        }

        @Override
        public void keyPressed(KeyEvent e) 
        {
            // Print the key pressed message
            sl.setText("Key Pressed: " + KeyEvent.getKeyText(e.getKeyCode()));
             if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                sl.setText("Entered text: " + textField.getText());
               
            }
        }

        @Override
        public void keyReleased(KeyEvent e) 
        {
            // Print the key released message
            sl.setText("Key Released: " + KeyEvent.getKeyText(e.getKeyCode()));
        }
    }
}


