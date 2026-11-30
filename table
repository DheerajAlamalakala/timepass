import java.io.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;

public class table extends JFrame {
    private JTable table;

    public table() {
        setTitle("Display Data in Table");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a table model
        DefaultTableModel model = new DefaultTableModel();
        table = new JTable(model);

        // Add columns to the table model
        model.addColumn("Column 1");
        model.addColumn("Column 2");
        model.addColumn("Column 3");
        model.addColumn("Column 4");

        // Read data from file and populate table model
        try (Scanner scanner = new Scanner(new File("Table.txt"))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(",");
                model.addRow(data);
            }
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error reading file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        // Add table to JScrollPane
        JScrollPane scrollPane = new JScrollPane(table);
        getContentPane().add(scrollPane);

        setVisible(true);
    }

    public static void main(String[] args) {
        
            
                new table();
            
    }
}

