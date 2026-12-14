
# QuizGenius AI

An AI-powered desktop quiz application developed using Java, MySQL and Google Gemini API.

## Features

- Interactive Java Swing graphical interface
- Five predefined quiz categories
- Dynamic AI-generated quiz questions
- Custom topic selection
- 30-second countdown timer
- Automatic score and accuracy calculation
- Instant answer feedback
- MySQL database integration
- Quiz performance history
- Background API processing using SwingWorker

## Technologies Used

- Core Java
- Object-Oriented Programming
- Java Swing
- MySQL
- JDBC
- Google Gemini API
- Gson
- REST API
- JSON

## Project Structure

- Main.java
- Question.java
- QuestionBank.java
- QuizScreen.java
- DatabaseConnection.java
- ResultManager.java
- HistoryScreen.java
- GeminiAI.java
- database.sql

## How to Run

1. Install Java and MySQL.
2. Execute database.sql in MySQL Workbench.
3. Add MySQL Connector/J and Gson JAR files to lib.
4. Configure DB_PASSWORD and GEMINI_API_KEY as environment variables.
5. Compile the project:

   javac -cp "lib/*" -d out src/*.java

6. Run the application:

   java -cp "out:lib/*" Main

AI quiz generation requires internet access and a valid Gemini API key.

## Developer

Yashwant Singh
