import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class DeleteRecordPage extends JFrame {
    private JComboBox<String> columnDropdown;
    private JTextField valueField;
    private JButton deleteButton;
    private String tableName;
    private ArrayList<String> columnNames = new ArrayList<>();

    public DeleteRecordPage() {
        setTitle("Delete Record");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));

        tableName = JOptionPane.showInputDialog(this, "Enter table name:");
        if (tableName == null || tableName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Table name cannot be empty.");
            dispose();
            return;
        }

        loadColumns();

        JLabel selectColumnLabel = new JLabel("Select condition column:");
        columnDropdown = new JComboBox<>(columnNames.toArray(new String[0]));

        JLabel valueLabel = new JLabel("Enter value to match:");
        valueField = new JTextField();

        deleteButton = new JButton("Delete Record");
        deleteButton.addActionListener(e -> deleteRecord());

        add(selectColumnLabel);
        add(columnDropdown);
        add(valueLabel);
        add(valueField);
        add(deleteButton);

        setVisible(true);
    }

    private void loadColumns() {
        try (Connection conn = getConnection()) {
            DatabaseMetaData meta = conn.getMetaData();
            ResultSet columns = meta.getColumns(null, null, tableName, null);

            while (columns.next()) {
                columnNames.add(columns.getString("COLUMN_NAME"));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading columns: " + ex.getMessage());
            ex.printStackTrace();
            dispose();
        }
    }

    private void deleteRecord() {
        String column = (String) columnDropdown.getSelectedItem();
        String value = valueField.getText().trim();

        if (value.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a value to match.");
            return;
        }

        String query = "DELETE FROM " + tableName + " WHERE " + column + " = ?";

        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, value);
            int deleted = pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, deleted + " record(s) deleted.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error deleting record: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/PROJECT";
        String user = "root";
        String password = "prince23400";
        return DriverManager.getConnection(url, user, password);
    }

    public static void main(String[] args) {
        new DeleteRecordPage();
    }
}
