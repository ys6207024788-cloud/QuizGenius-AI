
import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    public Main() {

        setTitle("QuizGenius AI");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(240, 242, 255));
        panel.setLayout(new BorderLayout(20, 20));

        JLabel title = new JLabel(
            "QuizGenius AI", SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(new Color(67, 56, 202));

        JLabel subtitle = new JLabel(
            "Learn. Practice. Improve.",
            SwingConstants.CENTER);

        subtitle.setFont(new Font("Arial", Font.PLAIN, 18));

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);
        header.add(title);
        header.add(subtitle);

        JPanel buttons = new JPanel(new GridLayout(3, 2, 20, 20));
        buttons.setOpaque(false);
        buttons.setBorder(
            BorderFactory.createEmptyBorder(20, 30, 30, 30));

        String[] categories = {
            "Java Programming",
            "SQL and DBMS",
            "Aptitude",
            "General Knowledge",
            "Artificial Intelligence",
            "Generate AI Quiz"
        };

        for (String category : categories) {

            JButton button = new JButton(category);

            button.setFont(
                new Font("Arial", Font.BOLD, 17));

            button.setBackground(new Color(67, 56, 202));
            button.setForeground(Color.WHITE);
            button.setOpaque(true);
            button.setBorderPainted(false);
            button.setFocusPainted(false);

           button.addActionListener(e -> {

    if (category.equals("Generate AI Quiz")) {

        
String topic = JOptionPane.showInputDialog(
    this, "Enter your quiz topic:");

if (topic != null && !topic.isBlank()) {

    button.setEnabled(false);
    button.setText("Generating Quiz...");

    new SwingWorker<java.util.ArrayList<Question>, Void>() {

        protected java.util.ArrayList<Question>
                doInBackground() throws Exception {

            return GeminiAI.generateQuestions(topic);
        }

        protected void done() {

            button.setEnabled(true);
            button.setText("Generate AI Quiz");

            try {

                new QuizScreen("AI - " + topic, get());

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                    Main.this,
                    "AI Error: " + ex.getMessage());
            }
        }

    }.execute();
}


    } else {

        new QuizScreen(category);
    }
});

            buttons.add(button);
        }

        panel.add(header, BorderLayout.NORTH);
        panel.add(buttons, BorderLayout.CENTER);
        JButton historyButton = new JButton("View Performance History");

historyButton.setFont(new Font("Arial", Font.BOLD, 18));

historyButton.setBackground(new Color(22, 163, 74));

historyButton.setForeground(Color.WHITE);

historyButton.setOpaque(true);

historyButton.setBorderPainted(false);

historyButton.setPreferredSize(new Dimension(800, 50));

historyButton.addActionListener(e -> new HistoryScreen());

panel.add(historyButton, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}

