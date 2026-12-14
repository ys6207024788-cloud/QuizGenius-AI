
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ResultManager {

    public static boolean saveResult(
            String category,
            int totalQuestions,
            int correctAnswers,
            double percentage) {

        String sql = "INSERT INTO quiz_results "
            + "(category, total_questions, "
            + "correct_answers, percentage) "
            + "VALUES (?, ?, ?, ?)";

        try (Connection conn =
                DatabaseConnection.getConnection();

             PreparedStatement ps =
                conn.prepareStatement(sql)) {

            ps.setString(1, category);
            ps.setInt(2, totalQuestions);
            ps.setInt(3, correctAnswers);
            ps.setDouble(4, percentage);

            ps.executeUpdate();

            System.out.println(
                "Quiz result saved successfully!");

            return true;

        } catch (SQLException e) {

            System.out.println(
                "Error saving result: " + e.getMessage());

            return false;
        }
    }
}
