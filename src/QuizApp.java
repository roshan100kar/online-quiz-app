import java.util.*;

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = 0;

        // Create questions
        Question[] questions = {
                new Question("Which programming language is platform independent?",
                        new String[]{"C", "C++", "Java", "Python"}, 3),

                new Question("Who is known as the father of computers?",
                        new String[]{"Charles Babbage", "Alan Turing", "Dennis Ritchie", "Bill Gates"}, 1),

                new Question("Which data structure uses FIFO principle?",
                        new String[]{"Stack", "Queue", "Linked List", "Tree"}, 2),

                new Question("Which keyword is used to inherit a class in Java?",
                        new String[]{"implement", "extends", "inherits", "instanceof"}, 2)
        };

        System.out.println("===== Welcome to the Console Quiz Application =====");

        // Loop through questions
        for (Question q : questions) {
            q.display();
            System.out.print("Enter your answer (1-" + q.options.length + "): ");
            int userAnswer = sc.nextInt();

            if (q.isCorrect(userAnswer)) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + q.correctOption + ". " + q.options[q.correctOption - 1]);
            }
        }

        // Final Score
        System.out.println("\n===== Quiz Finished! =====");
        System.out.println("Your Score: " + score + "/" + questions.length);

        sc.close();
    }
}
