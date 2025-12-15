import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import javax.swing.table.DefaultTableCellRenderer;

public class SALARY25 extends JFrame {
    
    public SALARY25() {
        // Frame setup
        setTitle("Salary Breakdown");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Dispose on close, don't exit the app
        setSize(500, 300);
        
        // Table column names
        String[] columns = {"Description", "Amount (INR)"};
        
        // Salary data for the teacher
        double basicSalary = 30000;      // Base salary
        double hra = basicSalary * 0.2;  // House Rent Allowance (20% of basic)
        double da = basicSalary * 0.1;   // Dearness Allowance (10% of basic)
        double travelAllowance = 1500;   // Fixed travel allowance
        double medicalAllowance = 1000;  // Fixed medical allowance
        double pf = basicSalary * 0.12;  // Provident Fund (12% of basic)
        double professionalTax = 200;    // Professional Tax (fixed)
        
        // Calculating gross and net salary
        double grossSalary = basicSalary + hra + da + travelAllowance + medicalAllowance;
        double totalDeductions = pf + professionalTax;
        double netSalary = grossSalary - totalDeductions;
        
        // Data for the table
        Object[][] data = {
            {"Basic Salary", basicSalary},
            {"House Rent Allowance (HRA)", hra},
            {"Dearness Allowance (DA)", da},
            {"Travel Allowance", travelAllowance},
            {"Medical Allowance", medicalAllowance},
            {"Gross Salary", grossSalary},
            {"Provident Fund (PF)", pf},
            {"Professional Tax", professionalTax},
            {"Total Deductions", totalDeductions},
            {"Net Salary", netSalary}
        };
        
        // Table model and JTable setup
        DefaultTableModel model = new DefaultTableModel(data, columns);
        JTable table = new JTable(model);
        
        // Set table cell renderer for centering text
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // Setting font size for table headers and cells
        Font font = new Font("Arial", Font.PLAIN, 16); // Change 16 to desired font size
        table.setFont(font);
        table.setRowHeight(25); // Adjust row height for better readability
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        
        // Adding table to scroll pane
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        
        // Frame visibility
        setLocationRelativeTo(null);  // Center the frame
        setVisible(true); // Make the frame visible
    }

    public static void main(String[] args) {
        // Launch the Salary window
        SwingUtilities.invokeLater(() -> new SALARY25());
    }
}
