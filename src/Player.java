import java.io.File;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.util.Comparator;

public class Player {
    private final String name;
    private double finalScore;
    private static final Random random = new Random();
    private String targetRank;
    private int requiredMatches;
    private int guessNumber;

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

    // Consolidated helper method for displaying top scores from any file path
    public static void displayTopScores(String filePath) {
        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("\nNo high score file found yet. Play a game first!");
            return;
        }

        try {
            List<String> lines = Files.readAllLines(file.toPath());

            if (lines.isEmpty()) {
                System.out.println("\nNo high scores recorded yet.");
                return;
            }

            // Helper structure to parse once and avoid repeated splitting during sorting
            class ScoreEntry {
                String line;
                double score;
                ScoreEntry(String line, double score) {
                    this.line = line;
                    this.score = score;
                }
            }

            List<ScoreEntry> entries = new ArrayList<>();
            for (String line : lines) {
                String[] parts = line.split(" - ");
                if (parts.length >= 2) {
                    try {
                        double score = Double.parseDouble(parts[1]);
                        entries.add(new ScoreEntry(line, score));
                    } catch (NumberFormatException ignored) {}
                }
            }

            // Sort once numerically by score
            entries.sort(Comparator.comparingDouble(e -> e.score));

            int limit = Math.min(entries.size(), 5);
            for (int i = 0; i < limit; i++) {
                System.out.printf("%d) %s%n", i + 1, entries.get(i).line);
            }

        } catch (Exception e) {
            System.out.println("Could not read or parse the high score file.");
        }
    }

    public void chooseComputerTurn() {
        targetRank = Card.RANKS[random.nextInt(Card.RANKS.length)];
        requiredMatches = random.nextInt(3) + 2; // 2–4
        guessNumber = random.nextInt(52) + 1;    // 1–52
    }

    public String getTargetRank() {
        return targetRank;
    }

    public int getRequiredMatches() {
        return requiredMatches;
    }

    public int getGuessNumber() {
        return guessNumber;
    }
}