
import java.util.ArrayList;

public class QuestionBank {

    public static ArrayList<Question> getQuestions(
            String category) {

        ArrayList<Question> questions = new ArrayList<>();

        switch (category) {

            case "Java Programming":

                questions.add(new Question(
                    "Who developed Java?",
                    new String[]{"James Gosling", "Dennis Ritchie",
                    "Guido van Rossum", "Bjarne Stroustrup"}, 0));

                questions.add(new Question(
                    "Which keyword is used for inheritance?",
                    new String[]{"implements", "extends",
                    "import", "static"}, 1));

                questions.add(new Question(
                    "What does JVM stand for?",
                    new String[]{"Java Variable Method",
                    "Java Visual Machine",
                    "Java Virtual Machine",
                    "Java Verified Method"}, 2));

                break;

            case "SQL and DBMS":

                questions.add(new Question(
                    "Which command retrieves data?",
                    new String[]{"INSERT", "DELETE",
                    "SELECT", "UPDATE"}, 2));

                questions.add(new Question(
                    "Which key uniquely identifies a record?",
                    new String[]{"Foreign Key", "Primary Key",
                    "Secondary Key", "None"}, 1));

                questions.add(new Question(
                    "Which function counts records?",
                    new String[]{"SUM()", "AVG()",
                    "MAX()", "COUNT()"}, 3));

                break;

            case "Aptitude":

                questions.add(new Question(
                    "What is 20% of 500?",
                    new String[]{"50", "100", "150", "200"}, 1));

                questions.add(new Question(
                    "What is the square root of 144?",
                    new String[]{"10", "11", "12", "14"}, 2));

                questions.add(new Question(
                    "What is 15 multiplied by 6?",
                    new String[]{"60", "75", "90", "100"}, 2));

                break;

            case "General Knowledge":

                questions.add(new Question(
                    "What is the capital of India?",
                    new String[]{"Mumbai", "Kolkata",
                    "New Delhi", "Chennai"}, 2));

                questions.add(new Question(
                    "Which is the largest planet?",
                    new String[]{"Earth", "Mars",
                    "Jupiter", "Venus"}, 2));

                questions.add(new Question(
                    "How many continents are there?",
                    new String[]{"5", "6", "7", "8"}, 2));

                break;

            case "Artificial Intelligence":

                questions.add(new Question(
                    "What does AI stand for?",
                    new String[]{"Artificial Intelligence",
                    "Automatic Internet",
                    "Advanced Information",
                    "Artificial Input"}, 0));

                questions.add(new Question(
                    "Which is a machine learning technique?",
                    new String[]{"Linear Regression",
                    "HTML", "CSS", "File Compression"}, 0));

                questions.add(new Question(
                    "What does NLP stand for?",
                    new String[]{"Natural Language Processing",
                    "Network Logic Program",
                    "New Learning Process",
                    "Natural Linear Programming"}, 0));

                break;
        }

        return questions;
    }
}

