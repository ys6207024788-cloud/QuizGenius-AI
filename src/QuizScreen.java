
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class QuizScreen extends JFrame {

    private ArrayList<Question> questions;
    private int currentQuestion = 0;
    private int score = 0;
    private String category;
    private int timeLeft = 30;

    private JLabel questionLabel;
    private JLabel timerLabel;
    private JLabel progressLabel;

    private JButton[] optionButtons = new JButton[4];
    private Timer timer;

    public QuizScreen(String category) {
    this(category, QuestionBank.getQuestions(category));
}

public QuizScreen(String category, ArrayList<Question> questions) {
    this.category = category;
    this.questions = questions;

        setTitle("QuizGenius AI - " + category);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Questions are not available yet.");
            dispose();
            return;
        }

        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(
            20, 30, 20, 30));

        panel.setBackground(new Color(240, 242, 255));

        progressLabel = new JLabel();
        progressLabel.setFont(new Font("Arial", Font.BOLD, 16));

        timerLabel = new JLabel("Time: 30s");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        timerLabel.setForeground(Color.RED);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(progressLabel, BorderLayout.WEST);
        topPanel.add(timerLabel, BorderLayout.EAST);

        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 22));
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel header = new JPanel(new BorderLayout(10, 20));
        header.setOpaque(false);
        header.add(topPanel, BorderLayout.NORTH);
        header.add(questionLabel, BorderLayout.CENTER);

        JPanel optionsPanel = new JPanel(
            new GridLayout(4, 1, 10, 10));

        optionsPanel.setOpaque(false);

        for (int i = 0; i < 4; i++) {

            final int selected = i;

            optionButtons[i] = new JButton();
            optionButtons[i].setFont(
                new Font("Arial", Font.BOLD, 16));

            optionButtons[i].setBackground(
                new Color(67, 56, 202));

            optionButtons[i].setForeground(Color.WHITE);
            optionButtons[i].setOpaque(true);
            optionButtons[i].setBorderPainted(false);

            optionButtons[i].addActionListener(e ->
                checkAnswer(selected));

            optionsPanel.add(optionButtons[i]);
        }

        panel.add(header, BorderLayout.NORTH);
        panel.add(optionsPanel, BorderLayout.CENTER);

        add(panel);

        loadQuestion();

        setVisible(true);
    }

    private void loadQuestion() {

        if (currentQuestion >= questions.size()) {
            showResult();
            return;
        }

        Question q = questions.get(currentQuestion);

        questionLabel.setText(
            "<html><center>" + q.getQuestion()
            + "</center></html>");

        progressLabel.setText(
            "Question " + (currentQuestion + 1)
            + " of " + questions.size());

        String[] options = q.getOptions();

        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(options[i]);
        }

        startTimer();
    }

    private void startTimer() {

        if (timer != null) {
            timer.stop();
        }

        timeLeft = 30;
        timerLabel.setText("Time: 30s");

        timer = new Timer(1000, e -> {

            timeLeft--;

            timerLabel.setText("Time: " + timeLeft + "s");

            if (timeLeft <= 0) {
                timer.stop();

                JOptionPane.showMessageDialog(this,
                    "Time's up!");

                currentQuestion++;
                loadQuestion();
            }
        });

        timer.start();
    }

    private void checkAnswer(int selected) {

        timer.stop();

        Question q = questions.get(currentQuestion);

        if (selected == q.getCorrectAnswer()) {

            score++;

            JOptionPane.showMessageDialog(this,
                "Correct Answer!");

        } else {

            JOptionPane.showMessageDialog(this,
                "Wrong Answer!\nCorrect Answer: "
                + q.getOptions()[q.getCorrectAnswer()]);
        }

        currentQuestion++;
        loadQuestion();
    }

    private void showResult() {

        if (timer != null) {
            timer.stop();
        }

        double percentage =
            (score * 100.0) / questions.size();
        ResultManager.saveResult(
    category,
    questions.size(),
    score,
    percentage
);
        JOptionPane.showMessageDialog(this,
            "Quiz Completed!\n\n"
            + "Total Questions: " + questions.size()
            + "\nCorrect Answers: " + score
            + "\nWrong or Unanswered: "
            + (questions.size() - score)
            + "\nAccuracy: "
            + String.format("%.2f", percentage) + "%",
            "Quiz Result",
            JOptionPane.INFORMATION_MESSAGE);

        dispose();
    }

    @Override
    public void dispose() {
        if (timer != null) {
            timer.stop();
        }
        super.dispose();
    }
}
