import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class shape extends JFrame {
    private JPanel p;
    private int startX, startY, endX, endY;
    private ShapeType currentShapeType;

    // Enum to represent shape types
    private enum ShapeType {
        LINE, RECTANGLE, OVAL
    }

    public shape() 
    {
        setTitle("Shape Drawer");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialize drawing panel
        p = new JPanel() 
        {
            @Override
            protected void paintComponent(Graphics g)
            {
                super.paintComponent(g);
                // Draw current shape based on shape type
                switch (currentShapeType)
                {
                    case LINE:
                        g.setColor(Color.black);
                        g.drawLine(startX, startY, endX, endY);
                        break;
                    case RECTANGLE:
                        g.setColor(Color.blue);
                        int width = Math.abs(endX - startX);
                        int height = Math.abs(endY - startY);
                        g.drawRect(Math.min(startX, endX), Math.min(startY, endY), width, height);
                        break;
                    case OVAL:
                        g.setColor(Color.green);
                        width = Math.abs(endX - startX);
                        height = Math.abs(endY - startY);
                        g.drawOval(Math.min(startX, endX), Math.min(startY, endY), width, height);
                        break;
                }
            }
        };
        p.setBackground(Color.white);

        // Add mouse listeners to drawing panel
        p.addMouseListener(new MouseAdapter() 
        {
            @Override
            public void mousePressed(MouseEvent e) 
            {
                startX = e.getX();
                startY = e.getY();
                endX = startX;
                endY = startY;
            }

            @Override
            public void mouseReleased(MouseEvent e)
            {
                endX = e.getX();
                endY = e.getY();
                repaint();
            }
        });

        p.addMouseMotionListener(new MouseMotionAdapter() 
        {
            @Override
            public void mouseDragged(MouseEvent e)
            {
                endX = e.getX();
                endY = e.getY();
                repaint();
            }
        });

        // Create buttons for selecting shapes
        JButton lineButton = new JButton("Line");
        lineButton.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                currentShapeType = ShapeType.LINE;
            }
        });

        JButton rectangleButton = new JButton("Rectangle");
        rectangleButton.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                currentShapeType = ShapeType.RECTANGLE;
            }
        });

        JButton ovalButton = new JButton("Oval");
        ovalButton.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e) 
            {
                currentShapeType = ShapeType.OVAL;
            }
        });

        // Panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(lineButton);
        buttonPanel.add(rectangleButton);
        buttonPanel.add(ovalButton);

        // Layout for the frame
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(buttonPanel, BorderLayout.NORTH);
        getContentPane().add(p, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args)
    {
        
                new shape();
           
    }
}



