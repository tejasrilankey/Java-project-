import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Typetesting {

    public static void main(String[] args) throws IOException {

        String[] sentences = {
            "Artificial intelligence is transforming the world.",
            "Technology is evolving faster than ever before.",
            "Consistency is the key to mastering any skill.",
            "Every expert was once a beginner.",
            "Practice typing every day to improve speed.",
            "Smart work combined with hard work brings success.",
            "Discipline is more powerful than motivation.",
            "Learning to code opens many opportunities.",
            "Creativity makes problem solving more effective.",
            "The internet has changed the way we communicate."
        };

        File fc = new File("Typing.txt");
        fc.createNewFile(); // File not needed for logic

        String testText = sentences[(int)(Math.random() * sentences.length)];

        Scanner sc = new Scanner(System.in);

        System.out.println("------ SPEED TYPING TEST ------");
        System.out.println("Type the following sentence:\n");
        System.out.println(testText + "\n");
        System.out.println("Press ENTER when you are ready...");
        sc.nextLine();

        long startTime = System.currentTimeMillis();
        String typedText = sc.nextLine();
        long endTime = System.currentTimeMillis();

        double timeTaken = (endTime - startTime) / 1000.0;
        if (timeTaken < 0.5) timeTaken = 0.5; // Prevent division by tiny numbers

        int correctWords = countCorrectWords(testText, typedText);
        int totalWords = testText.split(" ").length;
        int incorrectWords = totalWords - correctWords;

        double accuracy = ((double) correctWords / totalWords) * 100;
        double wpm = (typedText.split(" ").length / timeTaken) * 60;

        System.out.println("\n------ RESULT ------");
        System.out.printf("Time Taken: %.2f seconds\n", timeTaken);
        System.out.println("Correct Words: " + correctWords);
        System.out.println("Incorrect Words: " + incorrectWords);
        System.out.printf("Accuracy: %.2f%%\n", accuracy);
        System.out.printf("Typing Speed: %.2f WPM\n", wpm);
    }

    // Compare case-insensitive and remove punctuation
    public static int countCorrectWords(String original, String typed) {

        String[] originalWords = original.toLowerCase().replaceAll("[^a-z ]", "").split(" ");
        String[] typedWords = typed.toLowerCase().replaceAll("[^a-z ]", "").split(" ");

        int count = 0;
        int length = Math.min(originalWords.length, typedWords.length);

        for (int i = 0; i < length; i++) {
            if (originalWords[i].equals(typedWords[i])) {
                count++;
            }
        }
        return count;
    }
}