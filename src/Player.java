import java.io.File;
import java.io.FileWriter;

public class Player {
    private final String name;
    private double finalScore;

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public double calculateFinalScore(int guess, int cardsDealt, int matches) {
        if (matches <= 0) {
            throw new IllegalArgumentException("Matches must be greater than zero.");
        }

        finalScore = Math.abs(guess - cardsDealt) / (double) matches;
        return finalScore;
    }

    public double getFinalScore() {
        return finalScore;
    }

    public static void displayTopHighScores() {
        File file = new File("src/highscore.txt");

        // Check if the file exists yet (prevents errors on the very first run)
        if (!file.exists()) {
            System.out.println("\nNo high score file found yet. Play a game first!");
            return;
        }

        try {
            // Read all lines from the text file into a List
            java.util.List<String> lines = java.nio.file.Files.readAllLines(file.toPath());

            if (lines.isEmpty()) {
                System.out.println("\nNo high scores recorded yet.");
                return;
            }

            // Sort the lines numerically by score (assuming format "Name - Score")
            lines.sort((line1, line2) -> {
                double score1 = Double.parseDouble(line1.split(" - ")[1]);
                double score2 = Double.parseDouble(line2.split(" - ")[1]);
                return Double.compare(score1, score2);
            });

            // Loop through up to the top 5 scores
            int limit = Math.min(lines.size(), 5);
            for (int i = 0; i < limit; i++) {
                System.out.printf("%d) %s%n", i + 1, lines.get(i));
            }

        } catch (Exception e) {
            System.out.println("Could not read or parse the high score file.");
        }
    }

    public static void displayTop2Rank() {
        File file = new File("src/highscore_2.txt");

        // Check if the file exists yet (prevents errors on the very first run)
        if (!file.exists()) {
            System.out.println("\nNo rank 2 score file found yet. Play a game first!");
            return;
        }

        try {
            // Read all lines from the text file into a List
            java.util.List<String> lines = java.nio.file.Files.readAllLines(file.toPath());

            if (lines.isEmpty()) {
                System.out.println("\nNo rank 2 scores recorded yet.");
                return;
            }

            // Sort the lines numerically by score (assuming format "Name - Score")
            lines.sort((line1, line2) -> {
                double score1 = Double.parseDouble(line1.split(" - ")[1]);
                double score2 = Double.parseDouble(line2.split(" - ")[1]);
                return Double.compare(score1, score2);
            });

            // Loop through up to the top 5 scores
            int limit = Math.min(lines.size(), 5);
            for (int i = 0; i < limit; i++) {
                System.out.printf("%d) %s%n", i + 1, lines.get(i));
            }

        } catch (Exception e) {
            System.out.println("Could not read or parse the rank 2 score file.");
        }
    }

    public static void displayTop3Rank() {
        File file = new File("src/highscore_3.txt");

            // Check if the file exists yet (prevents errors on the very first run)
            if (!file.exists()) {
                System.out.println("\nNo rank 3 score file found yet. Play a game first!");
                return;
            }

            try {
                // Read all lines from the text file into a List
                java.util.List<String> lines = java.nio.file.Files.readAllLines(file.toPath());

                if (lines.isEmpty()) {
                    System.out.println("\nNo rank 3 scores recorded yet.");
                    return;
                }

                // Sort the lines numerically by score (assuming format "Name - Score")
                lines.sort((line1, line2) -> {
                    double score1 = Double.parseDouble(line1.split(" - ")[1]);
                    double score2 = Double.parseDouble(line2.split(" - ")[1]);
                    return Double.compare(score1, score2);
                });

                // Loop through up to the top 5 scores
                int limit = Math.min(lines.size(), 5);
                for (int i = 0; i < limit; i++) {
                    System.out.printf("%d) %s%n", i + 1, lines.get(i));
                }

            } catch (Exception e) {
                System.out.println("Could not read or parse the rank 3 score file.");
            }

    }

    public static void displayTop4Rank() {
        File file = new File("src/highscore_4.txt");

        // Check if the file exists yet (prevents errors on the very first run)
        if (!file.exists()) {
            System.out.println("\nNo rank 4 score file found yet. Play a game first!");
            return;
        }

        try {
            // Read all lines from the text file into a List
            java.util.List<String> lines = java.nio.file.Files.readAllLines(file.toPath());

            if (lines.isEmpty()) {
                System.out.println("\nNo rank 4 scores recorded yet.");
                return;
            }

            // Sort the lines numerically by score (assuming format "Name - Score")
            lines.sort((line1, line2) -> {
                double score1 = Double.parseDouble(line1.split(" - ")[1]);
                double score2 = Double.parseDouble(line2.split(" - ")[1]);
                return Double.compare(score1, score2);
            });

            // Loop through up to the top 5 scores
            int limit = Math.min(lines.size(), 5);
            for (int i = 0; i < limit; i++) {
                System.out.printf("%d) %s%n", i + 1, lines.get(i));
            }

        } catch (Exception e) {
            System.out.println("Could not read or parse the rank 4 score file.");
        }
    }
}