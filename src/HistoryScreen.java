
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class HistoryScreen extends JFrame {

    public HistoryScreen() {

        setTitle("QuizGenius AI - Performance History");
        setSize(900, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel(
            "Quiz Performance History",
            SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(67, 56, 202));

        String[] columns = {
            "ID", "Category", "Total Questions",
            "Correct Answers", "Accuracy", "Date"
        };

        DefaultTableModel model =
            new DefaultTableModel(columns, 0) {
                public boolean isCellEditable(
                    int row, int column) {
                    return false;
                }
            };

        JTable table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        String sql =
            "SELECT * FROM quiz_results ORDER BY id DESC";

        try (Connection conn =
                DatabaseConnection.getConnection();

             Statement stmt = conn.createStatement();

             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                model.addRow(new Object[] {
                    rs.getInt("id"),
                    rs.getString("category"),
                    rs.getInt("total_questions"),
                    rs.getInt("correct_answers"),
                    String.format("%.2f%%",
                        rs.getDouble("percentage")),
                    rs.getTimestamp("quiz_date")
                });
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage());
        }

        setLayout(new BorderLayout(15, 15));

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }
}
