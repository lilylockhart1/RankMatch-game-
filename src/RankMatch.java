import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;
import java.io.File;
import java.io.FileWriter;

public class RankMatch {
    public static void main(String[] args) throws Exception{

        Scanner keyboard = new Scanner(System.in);
        int numOfPlayers = 0;
        int matches = 0;
        int numberOfCardsDealt = 0;

        FileWriter fileOut = new FileWriter("src/highscore.txt", true);
        FileWriter fileOut2 = new FileWriter("src/highscore_2.txt", true);
        FileWriter fileOut3 = new FileWriter("src/highscore_3.txt", true);
        FileWriter fileOut4 = new FileWriter("src/highscore_4.txt", true);

        ArrayList<TurnRecord> gameHistory = new ArrayList<>();

        System.out.println("\n****************************");
        System.out.println("*** Welcome to RankMatch ***");
        System.out.println("****************************");

        System.out.print("\nHow many players? (1-4): ");
        numOfPlayers = keyboard.nextInt();

        while (numOfPlayers < 1 || numOfPlayers > 4) {
            System.out.println("Invalid number of players. Please enter a number between 1 and 4.");
            System.out.print("\nHow many players? (1-4): ");
            numOfPlayers = keyboard.nextInt();
        }

        Player[] players = new Player[numOfPlayers];

        for (int i = 1; i <= numOfPlayers; i++) {
            System.out.print("Enter the name for Player " + i + ": ");
            players[i - 1] = new Player(keyboard.next());
            String targetRank;
            int requiredMatches;
            int guessNumber;
            if (players[i - 1].getName().equalsIgnoreCase("Computer")) {
                players[i - 1].chooseComputerTurn();

                targetRank = players[i - 1].getTargetRank();
                requiredMatches = players[i - 1].getRequiredMatches();
                guessNumber = players[i - 1].getGuessNumber();

                System.out.println("Computer chose rank " + targetRank
                        + ", " + requiredMatches + " matches, and guessed "
                        + guessNumber + " cards.");
            }
        }

        System.out.println();

        // Player turns loop
        // Player turns loop
        for (int i = 1; i <= numOfPlayers; i++) {
            String targetRank;
            int requiredMatches;
            int guessNumber;

            // Check if this player is the computer
            if (players[i - 1].getName().equalsIgnoreCase("Computer")) {
                players[i - 1].chooseComputerTurn();
                targetRank = players[i - 1].getTargetRank();
                requiredMatches = players[i - 1].getRequiredMatches();
                guessNumber = players[i - 1].getGuessNumber();

                // Mimic the exact layout/prompts of a human player turn
                System.out.print("\n" + players[i - 1].getName() + ", choose a target rank (2, 3, 4, 5, 6, 7, 8, 9 , 10, Jack, Queen, King, Ace): ");
                System.out.println(targetRank);

                System.out.print("How many rank matches are required? (2-4): ");
                System.out.println(requiredMatches);

                System.out.print("How many cards do you think will be dealt before " + requiredMatches + " of rank " + targetRank + " are found? ");
                System.out.println(guessNumber);
                System.out.println();
            } else {
                // Normal human player prompts
                System.out.print("\n" + players[i - 1].getName() + ", choose a target rank (2, 3, 4, 5, 6, 7, 8, 9 , 10, Jack, Queen, King, Ace): ");
                targetRank = keyboard.next();

                while (!Arrays.asList("2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace").contains(targetRank)) {
                    System.out.println("Invalid rank. Please choose a valid rank.");
                    System.out.print("\n" + players[i - 1].getName() + ", choose a target rank (2, 3, 4, 5, 6, 7, 8, 9 , 10, Jack, Queen, King, Ace): ");
                    targetRank = keyboard.next();
                }

                System.out.print("How many rank matches are required? (2-4): ");
                requiredMatches = keyboard.nextInt();

                while (requiredMatches < 2 || requiredMatches > 4) {
                    System.out.println("Invalid number of matches. Please enter a number between 2 and 4.");
                    System.out.print("How many rank matches are required? (2-4): ");
                    requiredMatches = keyboard.nextInt();
                }

                System.out.print("How many cards do you think will be dealt before " + requiredMatches + " of rank " + targetRank + " are found? ");
                guessNumber = keyboard.nextInt();
                System.out.println();

                while (guessNumber < 1 || guessNumber > 52) {
                    System.out.println("Invalid guess. Please enter a number between 1 and 52.");
                    System.out.print("How many cards do you think will be dealt before " + requiredMatches + " of rank " + targetRank + " are found? ");
                    guessNumber = keyboard.nextInt();
                }
            }

            System.out.println("Dealing cards...");

            ArrayList<String> turnCards = new ArrayList<>();

            matches = 0;
            numberOfCardsDealt = 0;

            Deck gameDeck = new Deck();
            Deck previousCard = gameDeck.deal();
            System.out.println(previousCard);
            turnCards.add(previousCard.toString());

            for (int each_card = 1; each_card < 52; each_card++) {
                Deck currentCard = gameDeck.deal();
                System.out.println(currentCard);
                turnCards.add(currentCard.toString());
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

            // Calculate final score and format strictly to 1 decimal place using String.format
            System.out.println();
            System.out.println(players[i - 1].getName() + " guessed " + guessNumber + " cards before finding " + matches + " matches of rank " + targetRank + ".");
            double score = players[i - 1].calculateFinalScore(guessNumber, numberOfCardsDealt, matches);
            String formattedScore = String.format("%.1f", score);

            System.out.println("Actual cards dealt: " + numberOfCardsDealt + ". Calculation: abs(" + numberOfCardsDealt + " - " + guessNumber + ") / " + matches);
            System.out.printf("%s's final score for this turn is : %.1f%n", players[i - 1].getName(), score);

            // Write to files with formatted score string to ensure 1dp consistency
            fileOut.write(players[i - 1].getName() + " - " + formattedScore + "\n");

            if (requiredMatches == 2){
                fileOut2.write(players[i - 1].getName() + " - " + formattedScore + "\n");
            } else if (requiredMatches == 3){
                fileOut3.write(players[i - 1].getName() + " - " + formattedScore + "\n");
            } else if (requiredMatches == 4){
                fileOut4.write(players[i - 1].getName() + " - " + formattedScore + "\n");
            } else {
                fileOut.write(players[i - 1].getName() + " - " + formattedScore + "\n");
            }

            gameHistory.add(new TurnRecord(
                    players[i - 1].getName(),
                    targetRank,
                    requiredMatches,
                    guessNumber,
                    new ArrayList<>(turnCards),
                    numberOfCardsDealt,
                    score
            ));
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
            System.out.println("\nOverall High Score Table:");
            Player.displayTopHighScores();

            System.out.println("\nHigh Score Table for 2 Rank Matches:");
            Player.displayTop2Rank();

            System.out.println("\nHigh Score Table for 3 Rank Matches:");
            Player.displayTop3Rank();

            System.out.println("\nHigh Score Table for 4 Rank Matches:");
            Player.displayTop4Rank();
        }

        System.out.print("\nView the replay? (y/n): ");
        String viewReplay = keyboard.next().toLowerCase();

        if (viewReplay.equals("y")) {
            gameHistory.sort(Comparator.comparingDouble(TurnRecord::getFinalScore));
            System.out.println("\nReplaying the entire game...");
            for (TurnRecord record : gameHistory) {
                record.displayReplay();
                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        System.out.println("\n*****************************");
        System.out.println("*** Thank You For Playing ***");
        System.out.println("*****************************");

        keyboard.close();
    }
}