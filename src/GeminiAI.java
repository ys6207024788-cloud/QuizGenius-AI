
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import com.google.gson.*;

public class GeminiAI {

    private static final String API_KEY =
        System.getenv("GEMINI_API_KEY");

    private static final String API_URL =
        "https://generativelanguage.googleapis.com/v1beta/models/"
        + "gemini-3.5-flash-lite:generateContent";

    public static ArrayList<Question> generateQuestions(
            String topic) throws Exception {

        if (API_KEY == null || API_KEY.isBlank()) {
            throw new Exception("Gemini API key is missing.");
        }

        String prompt =
            "Generate 5 multiple choice questions on "
            + topic
            + ". Return only a JSON array. "
            + "Each object must have question, options "
            + "(array of 4 strings), and correctAnswer "
            + "(integer index from 0 to 3).";

        JsonObject part = new JsonObject();
        part.addProperty("text", prompt);

        JsonArray parts = new JsonArray();
        parts.add(part);

        JsonObject content = new JsonObject();
        content.add("parts", parts);

        JsonArray contents = new JsonArray();
        contents.add(content);

        JsonObject body = new JsonObject();
        body.add("contents", contents);

        JsonObject config = new JsonObject();
        config.addProperty(
            "responseMimeType", "application/json");

        body.add("generationConfig", config);

        HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(15))
            .build();

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(API_URL))
            .timeout(Duration.ofSeconds(60))
            .header("Content-Type", "application/json")
            .header("x-goog-api-key", API_KEY)
            .POST(HttpRequest.BodyPublishers.ofString(
                body.toString()))
            .build();

        HttpResponse<String> response =
            client.send(request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new Exception(
                "Gemini API error: " + response.statusCode());
        }

        JsonObject json = JsonParser
            .parseString(response.body())
            .getAsJsonObject();

        String text = json.getAsJsonArray("candidates")
            .get(0).getAsJsonObject()
            .getAsJsonObject("content")
            .getAsJsonArray("parts")
            .get(0).getAsJsonObject()
            .get("text").getAsString();

        JsonArray array = JsonParser
            .parseString(text).getAsJsonArray();

        ArrayList<Question> questions = new ArrayList<>();

        for (JsonElement element : array) {

            JsonObject obj = element.getAsJsonObject();

            String question =
                obj.get("question").getAsString();

            String[] options = new Gson().fromJson(
                obj.get("options"), String[].class);

            int correctAnswer =
                obj.get("correctAnswer").getAsInt();

            if (options.length == 4
                    && correctAnswer >= 0
                    && correctAnswer < 4) {

                questions.add(new Question(
                    question, options, correctAnswer));
            }
        }

        if (questions.size() != 5) {
            throw new Exception(
                "AI did not generate 5 valid questions.");
        }

        return questions;
    }

    public static void main(String[] args) {

        try {
            ArrayList<Question> questions =
                generateQuestions("Computer Networks");

            for (Question q : questions) {

                System.out.println(q.getQuestion());

                for (String option : q.getOptions()) {
                    System.out.println("- " + option);
                }

                System.out.println("Correct Answer: "
                    + q.getOptions()[q.getCorrectAnswer()]);

                System.out.println();
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
