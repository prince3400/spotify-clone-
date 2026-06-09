import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class AddRecordPage extends JFrame {
    private JPanel formPanel;
    private JButton submitButton;
    private ArrayList<JTextField> inputFields = new ArrayList<>();
    private ArrayList<String> columnNames = new ArrayList<>();
    private String tableName;

    public AddRecordPage() {
        setTitle("Add Record");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        tableName = JOptionPane.showInputDialog(this, "Enter table name:");
        if (tableName == null || tableName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Table name cannot be empty.");
            dispose();
            return;
        }

        formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(formPanel);
        add(scrollPane, BorderLayout.CENTER);

        loadColumns();

        submitButton = new JButton("Add Record");
        submitButton.addActionListener(e -> insertRecord());
        add(submitButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadColumns() {
        try (Connection conn = getConnection()) {
            DatabaseMetaData meta = conn.getMetaData();
            ResultSet columns = meta.getColumns(null, null, tableName, null);

            while (columns.next()) {
                String colName = columns.getString("COLUMN_NAME");
                String isAutoIncrement = columns.getString("IS_AUTOINCREMENT");

                if (!"YES".equalsIgnoreCase(isAutoIncrement)) {
                    columnNames.add(colName);
                    JLabel label = new JLabel("Enter value for " + colName + ":");
                    JTextField field = new JTextField();
                    formPanel.add(label);
                    formPanel.add(field);
                    inputFields.add(field);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading columns: " + ex.getMessage());
            ex.printStackTrace();
            dispose();
        }
    }

    private void insertRecord() {
        StringBuilder query = new StringBuilder("INSERT INTO " + tableName + " (");
        for (int i = 0; i < columnNames.size(); i++) {
            query.append(columnNames.get(i));
            if (i < columnNames.size() - 1) query.append(", ");
        }
        query.append(") VALUES (");
        for (int i = 0; i < columnNames.size(); i++) {
            query.append("?");
            if (i < columnNames.size() - 1) query.append(", ");
        }
        query.append(")");

        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(query.toString())) {
            for (int i = 0; i < inputFields.size(); i++) {
                pstmt.setString(i + 1, inputFields.get(i).getText().trim());
            }
            int rows = pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, rows + " record(s) added successfully.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Insert failed: " + ex.getMessage());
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
        new AddRecordPage();
    }
}
