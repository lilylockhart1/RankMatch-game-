import java.util.ArrayList;

public class TurnRecord {
    private String playerName;
    private String targetRank;
    private int requiredMatches;
    private int guessNumber;
    private ArrayList<String> cardsDealt;
    private int actualCardsDealt;
    private double finalScore;

    public TurnRecord(String playerName, String targetRank, int requiredMatches, int guessNumber, ArrayList<String> cardsDealt, int actualCardsDealt, double finalScore) {
        this.playerName = playerName;
        this.targetRank = targetRank;
        this.requiredMatches = requiredMatches;
        this.guessNumber = guessNumber;
        this.cardsDealt = cardsDealt;
        this.actualCardsDealt = actualCardsDealt;
        this.finalScore = finalScore;
    }

    public void displayReplay() {
        System.out.println("\n----------------------------------------");
        System.out.println("Replaying turn for: " + playerName);
        System.out.println("Target Rank: " + targetRank + " | Required Matches: " + requiredMatches);
        System.out.println("Guess: " + guessNumber);
        System.out.println("Dealing cards...");

        int matches = 0;
        for (String card : cardsDealt) {
            System.out.println(card);
            // Check if it matches the target rank to replicate your match counter logic
            // (Assuming card string contains the rank or you can check via your Deck/Card properties)
            if (card.toLowerCase().contains(targetRank.toLowerCase())) {
                matches++;
                System.out.println("Match found! " + matches + " of " + requiredMatches + " found.");
                if (matches == requiredMatches) {
                    break;
                }
            }
        }
        System.out.println("\n" + playerName + " guessed " + guessNumber + " cards and achieved a final score of: " + finalScore);
        System.out.println("----------------------------------------");
    }
}