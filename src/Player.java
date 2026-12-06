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
}