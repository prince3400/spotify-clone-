import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class UpdateRecordPage extends JFrame {

    private JTextField tableField, columnField, newValueField, conditionField;

    public UpdateRecordPage() {
        setTitle("Update Record");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Input fields
        panel.add(new JLabel("Table Name:"));
        tableField = new JTextField();
        panel.add(tableField);

        panel.add(new JLabel("Column :"));
        columnField = new JTextField();
        panel.add(columnField);

        panel.add(new JLabel("New Value:"));
        newValueField = new JTextField();
        panel.add(newValueField);

        panel.add(new JLabel("Condition (e.g., ID = 1):"));
        conditionField = new JTextField();
        panel.add(conditionField);

        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(e -> updateRecord());
        panel.add(updateButton);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        panel.add(cancelButton);

        add(panel);
        setVisible(true);
    }

    private void updateRecord() {
        String table = tableField.getText().trim();
        String column = columnField.getText().trim();
        String newValue = newValueField.getText().trim();
        String condition = conditionField.getText().trim();

        if (table.isEmpty() || column.isEmpty() || newValue.isEmpty() || condition.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        String query = "UPDATE " + table + " SET " + column + " = ? WHERE " + condition;

        String url = "jdbc:mysql://localhost:3306/PROJECT";
        String user = "root";
        String password = "prince23400";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, newValue); // using as string—modify if other types are needed
            int rowsAffected = stmt.executeUpdate();

            JOptionPane.showMessageDialog(this, rowsAffected + " record(s) updated.");
            dispose();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new UpdateRecordPage();
    }
}
