import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Random;

public class Result24 extends JFrame {

    public Result24() {
        setTitle("Student Result");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);  // Close this window when closed
        setLayout(new BorderLayout());

        // Create header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        
        // Create and set font for labels
        JLabel nameLabel = new JLabel("Name:\n Amit Rathore");
        JLabel classLabel = new JLabel("Class:\n 6th");
        Font boldFont = new Font("Arial", Font.BOLD, 20);
        nameLabel.setFont(boldFont);
        classLabel.setFont(boldFont);
        
        // Add labels to headerPanel
        headerPanel.add(nameLabel);
        headerPanel.add(Box.createVerticalStrut(10)); // Space between labels
        headerPanel.add(classLabel);

        // Create table
        String[] columnNames = {"Subject", "Max Marks", "Obtained Marks"};
        String[] subjects = {"Social Science", "Math", "Hindi", "English", "Science", "ART"};
        
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        table.setRowHeight(25);  // Reduce row height for less spacing
        table.setFont(new Font("Arial", Font.PLAIN, 14));  // Increase font size in table
        
        // Populate table with data
        Random random = new Random();
        int totalMarks = 0;
        int maxMarks = 600;
        
        for (String subject : subjects) {
            int obtainedMarks = random.nextInt(101); // Random marks from 0 to 100
            totalMarks += obtainedMarks;
            model.addRow(new Object[]{subject, 100, obtainedMarks});
        }

        // Calculate percentage
        double percentage = (totalMarks / (double) maxMarks) * 100;

        // Add total marks and percentage rows
        model.addRow(new Object[]{"Total", maxMarks, totalMarks});
        model.addRow(new Object[]{"Percentage", "", String.format("%.2f%%", percentage)});

        // Add components to frame
        add(headerPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Result23 resultPage = new Result23();
            resultPage.setVisible(true);
        });
    }
}
