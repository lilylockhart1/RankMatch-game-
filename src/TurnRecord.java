import java.util.ArrayList;

public class TurnRecord {
    private String playerName;
    private String targetRank;
    private int requiredMatches;
    private int guessNumber;
    private ArrayList<Card> cardsDealt;
    private int actualCardsDealt;
    private double finalScore;

    public double getFinalScore() {
        return finalScore;
    }

    public TurnRecord(String playerName, String targetRank, int requiredMatches, int guessNumber, ArrayList<Card> cardsDealt, int actualCardsDealt, double finalScore) {
        this.playerName = playerName;
        this.targetRank = targetRank;
        this.requiredMatches = requiredMatches;
        this.guessNumber = guessNumber;
        this.cardsDealt = cardsDealt;
        this.actualCardsDealt = actualCardsDealt;
        this.finalScore = finalScore;
    }

    public void displayReplay() {
        System.out.println("\nReplaying turn for: " + this.playerName);
        System.out.println("Target Rank: " + this.targetRank + " | Required Matches: " + this.requiredMatches);
        System.out.println("Guess: " + this.guessNumber);
        System.out.println("Dealing cards...");
        int matches = 0;

        for (Card card : this.cardsDealt) {
            System.out.println(card);
            if (card.getRank().equalsIgnoreCase(this.targetRank)) {
                ++matches;
                System.out.println("Match found! " + matches + " of " + this.requiredMatches + " found.");
                if (matches == this.requiredMatches) {
                    break;
                }
            }
        }
        System.out.printf("\n" + this.playerName + " guessed " + this.guessNumber + " cards and achieved a final score of : %.1f%n " + this.finalScore);
    }
}