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
        System.out.println("Replaying turn for: " + this.playerName);
        System.out.println("Target Rank: " + this.targetRank + " | Required Matches: " + this.requiredMatches);
        System.out.println("Guess: " + this.guessNumber);
        System.out.println("Dealing cards...");
        int matches = 0;

        for(String card : this.cardsDealt) {
            System.out.println(card);
            if (card.toLowerCase().contains(this.targetRank.toLowerCase())) {
                ++matches;
                System.out.println("Match found! " + matches + " of " + this.requiredMatches + " found.");
                if (matches == this.requiredMatches) {
                    break;
                }
            }
        }

        System.out.println("\n" + this.playerName + " guessed " + this.guessNumber + " cards and achieved a final score of: " + this.finalScore);
        System.out.println("----------------------------------------");
    }
}