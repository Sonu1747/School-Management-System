import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TT25 extends JFrame {

    public TT25() {
        setTitle("School Timetable");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Define table columns and initial empty data
        String[] columns = {"", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        String[][] data = {
            {"8:00 - 8:30", "Class-1 English", "Class-2 Social Science", "Class-1 English", "Class-2 Social Science", "Class-1 English", "Class-2 Social Science"},
            {"8:30 - 9:00", "Class-2 Social Science", "Class-1 English", "Class-2 Social Science", "", "", "Class-1 English"},
            {"9:00 - 9:30", "Class-3 Science", "", "", "", "Class-2 Social Science", ""},
            {"9:30 - 10:00", "", "Class-5 Science", "", "Class-1 English", "", "Class-4 English"},
            {"10:30 - 11:00", "L", "U", "N", "C", "H", "-"},
            {"11:00 - 11:30", "Class-4 English", "Class-3 Science", "", "", "","Class-5 Science"},
            {"11:30 - 12:00", "Class-5 Science", "", "", "", "", "Class-6 Social Science"},
            {"12:00 - 12:30", "", "Class-6 Social Science", "", "", "\"Class-5 Science\"", ""},
            {"12:30 - 1:00", "Class-6Social Science", "Class-4 English", "", "Class-6 Social Science", "", "Class-3 Science"}
        };

        // Create table with the data and column names
        DefaultTableModel model = new DefaultTableModel(data, columns);
        JTable table = new JTable(model);

        // Adjust table settings for appearance
        table.setRowHeight(40);  // Adjust row height
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        // Set preferred column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(100); // Time column width
        for (int i = 1; i < columns.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(120); // Day columns width
        }

        // Disable editing for the table cells
        table.setDefaultEditor(Object.class, null);

        // Add table to scroll pane for a better display
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Add scroll pane to frame
        add(scrollPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TT25().setVisible(true);
        });
    }
}
