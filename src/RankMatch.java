import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;
import java.io.File;
import java.io.FileWriter;

// add display for the other rank matches (2,3,4) and their high score tables
//need to fix why some arent going to 1 dp
// add a method to sort the high score file and display the top 5 scores

public class RankMatch {
    public static void main(String[] args) throws Exception{

        Scanner keyboard = new Scanner(System.in);
        int numOfPlayers = 0;
        int matches = 0;
        int numberOfCardsDealt = 0;
        File fileIn = new File("src/highscore.txt");
        FileWriter fileOut = new FileWriter("src/highscore.txt", true);
        FileWriter fileOut2 = new FileWriter("src/highscore_2.txt", true);
        FileWriter fileOut3 = new FileWriter("src/highscore_3.txt", true);
        FileWriter fileOut4 = new FileWriter("src/highscore_4.txt", true);

        System.out.println();
        System.out.println("****************************");
        System.out.println("*** Welcome to RankMatch ***");
        System.out.println("****************************");
        System.out.println();

        System.out.print("How many players? (1-4): ");
        numOfPlayers = keyboard.nextInt();

        if (numOfPlayers < 1 || numOfPlayers > 4) {
            System.out.println("Invalid number of players. Please enter a number between 1 and 4.");
        }

        Player[] players = new Player[numOfPlayers];

        for (int i = 1; i <= numOfPlayers; i++) {
            System.out.print("Enter the name for Player " + i + ": ");
            players[i - 1] = new Player(keyboard.next());
        }

        System.out.println();
        for (int i = 1; i <= numOfPlayers; i++) {
            System.out.print(players[i - 1].getName() + ", choose a target rank (2, 3, 4, 5, 6, 7, 8, 9 , 10, Jack, Queen, King, Ace): ");
            String targetRank = keyboard.next();

            System.out.print("How many rank matches are required? (2-4): ");
            int requiredMatches = keyboard.nextInt();

            System.out.print("How many cards do you think will be dealt before " + requiredMatches + " of rank " + targetRank + " are found? ");
            int guessNumber = keyboard.nextInt();
            System.out.println();
            System.out.println("Dealing cards...");

            matches = 0;
            numberOfCardsDealt = 0;

            Deck gameDeck = new Deck();
            Deck previousCard = gameDeck.deal();
            System.out.println(previousCard);

            for (int each_card = 1; each_card < 52; each_card++) {
                Deck currentCard = gameDeck.deal();
                System.out.println(currentCard);
                numberOfCardsDealt++;

                if (currentCard.getRank().equalsIgnoreCase(targetRank)) {
                    matches++;
                    System.out.println("Match found! " + matches + " of " + requiredMatches + " found.");
                }

                if (matches == requiredMatches) {
                    System.out.println("Found " + matches + " of " + requiredMatches);
                    break;
                }
            }

            // say how many cards were dealt, perform calculation and return final score(1dp)
            System.out.println();
            System.out.println(players[i - 1].getName() + " guessed " + guessNumber + " cards before finding " + matches + " matches of rank " + targetRank + ".");
            double score = players[i - 1].calculateFinalScore(guessNumber, numberOfCardsDealt, matches);
            System.out.println("Actual cards dealt: " + numberOfCardsDealt + ". Calculation: abs(" + numberOfCardsDealt + " - " + guessNumber + ") / " + matches);
            System.out.printf("%s's final score for this turn is : %.1f%n", players[i - 1].getName(), score);
            fileOut.write(players[i - 1].getName() + " - " + score + "\n");

            if (requiredMatches == 2){
            fileOut2.write(players[i - 1].getName() + " - " + score + "\n");
            } else if (requiredMatches == 3){
                fileOut3.write(players[i - 1].getName() + " - " + score + "\n");
            } else if (requiredMatches == 4){
                fileOut4.write(players[i - 1].getName() + " - " + score + "\n");
            } else {
                fileOut.write(players[i - 1].getName() + " - " + score + "\n");
            }

        }

        Arrays.sort(players, Comparator.comparingDouble(Player::getFinalScore));

        System.out.println("\nFinal scores:");
        for (int i = 0; i < players.length; i++) {
            System.out.printf("%d) %s : %.1f%n", i + 1, players[i].getName() + " final score ", players[i].getFinalScore());
        }

        fileOut.close();
        fileOut2.close();
        fileOut3.close();
        fileOut4.close();

        System.out.print("\nView the high score tables? (y/n): ");
        String viewHighScores = keyboard.next().toLowerCase();

        if (viewHighScores.equals("y")) {
            Scanner fileInput = new Scanner(new File("src/highscore.txt"));
            System.out.println("\nOverall High Score Table:");

            Player.displayTopHighScores();
            fileInput.close();

            System.out.println("\nHigh Score Table for 2 Rank Matches:");
            Player.displayTop2Rank();
            fileInput.close();

            System.out.println("\nHigh Score Table for 3 Rank Matches:");
            Player.displayTop3Rank();
            fileInput.close();

            System.out.println("\nHigh Score Table for 4 Rank Matches:");
            Player.displayTop4Rank();
            fileInput.close();
        }
    }
}