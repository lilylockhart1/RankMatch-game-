import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;
import java.io.FileWriter;




public class RankMatch {

    private static String readYesNo(Scanner keyboard, String prompt) {
        while (true) {
            System.out.print(prompt);
            String choice = keyboard.next().trim().toLowerCase();
            if (choice.equals("y") || choice.equals("n")) {
                return choice;
            }
            System.out.println("Invalid input. Please enter 'y' or 'n'.");
        }
    }

    private static String matchRankIgnoreCase(String input) {
        for (String rank : Card.RANKS) {
            if (rank.equalsIgnoreCase(input.trim())) {
                return rank;
            }
        }
        return null;
    }

    public static void main(String[] args) throws Exception {

        Scanner keyboard = new Scanner(System.in);
        String playAgain;

        System.out.println("\n****************************");
        System.out.println("*** Welcome to RankMatch ***");
        System.out.println("****************************");

        do {
            int numOfPlayers = 0;
            int matches = 0;
            int numberOfCardsDealt = 0;

            FileWriter fileOut = new FileWriter("src/highscore.txt", true);
            FileWriter fileOut2 = new FileWriter("src/highscore_2.txt", true);
            FileWriter fileOut3 = new FileWriter("src/highscore_3.txt", true);
            FileWriter fileOut4 = new FileWriter("src/highscore_4.txt", true);

            ArrayList<TurnRecord> gameHistory = new ArrayList<>();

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
            }

            System.out.println();

            for (int i = 1; i <= numOfPlayers; i++) {
                String targetRank;
                int requiredMatches;
                int guessNumber;

                if (players[i - 1].getName().equalsIgnoreCase("Computer")) {
                    players[i - 1].chooseComputerTurn();
                    targetRank = players[i - 1].getTargetRank();
                    requiredMatches = players[i - 1].getRequiredMatches();
                    guessNumber = players[i - 1].getGuessNumber();

                    System.out.println("\n" + players[i - 1].getName() + "'s turn:");
                    System.out.println("Chosen target rank: " + targetRank);
                    System.out.println("Required matches: " + requiredMatches);
                    System.out.println("Guessed cards: " + guessNumber);
                } else {
                    System.out.print("\n" + players[i - 1].getName() + ", choose a target rank (2, 3, 4, 5, 6, 7, 8, 9, 10, Jack, Queen, King, Ace): ");
                    targetRank = matchRankIgnoreCase(keyboard.next());

                    while (targetRank == null) {
                        System.out.println("Invalid rank. Please choose a valid rank.");
                        System.out.print("\n" + players[i - 1].getName() + ", choose a target rank (2, 3, 4, 5, 6, 7, 8, 9, 10, Jack, Queen, King, Ace): ");
                        targetRank = matchRankIgnoreCase(keyboard.next());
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

                ArrayList<Card> turnCards = new ArrayList<>();

                matches = 0;
                numberOfCardsDealt = 0;

                Deck gameDeck = new Deck();
                Card firstCard = gameDeck.deal();
                System.out.println(firstCard);
                turnCards.add(firstCard);
                numberOfCardsDealt++;

                if (firstCard.getRank().equalsIgnoreCase(targetRank)) {
                    matches++;
                    System.out.println("Match found! " + matches + " of " + requiredMatches + " found.");
                }

                if (matches < requiredMatches) {
                    for (int each_card = 1; each_card < 52; each_card++) {
                        Card currentCard = gameDeck.deal();
                        System.out.println(currentCard);
                        turnCards.add(currentCard);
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
                } else {
                    System.out.println("Found " + matches + " of " + requiredMatches);
                }

                System.out.println();
                System.out.println(players[i - 1].getName() + " guessed " + guessNumber + " cards before finding " + matches + " matches of rank " + targetRank + ".");
                double score = players[i - 1].calculateFinalScore(guessNumber, numberOfCardsDealt, matches);
                String formattedScore = String.format("%.1f", score);

                System.out.println("Actual cards dealt: " + numberOfCardsDealt + ". Calculation: abs(" + numberOfCardsDealt + " - " + guessNumber + ") / " + matches);
                System.out.printf("%s's final score for this turn is : %.1f%n", players[i - 1].getName(), score);

                fileOut.write(players[i - 1].getName() + " - " + formattedScore + "\n");

                if (requiredMatches == 2) {
                    fileOut2.write(players[i - 1].getName() + " - " + formattedScore + "\n");
                } else if (requiredMatches == 3) {
                    fileOut3.write(players[i - 1].getName() + " - " + formattedScore + "\n");
                } else if (requiredMatches == 4) {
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
            for (int j = 0; j < players.length; j++) {
                System.out.printf("%d) %s : %.1f%n", j + 1, players[j].getName() + " final score ", players[j].getFinalScore());
            }

            fileOut.close();
            fileOut2.close();
            fileOut3.close();
            fileOut4.close();

            String viewHighScores = readYesNo(keyboard, "\nView the high score tables? (y/n): ");

            if (viewHighScores.equals("y")) {
                System.out.println("\nOverall High Score Table:");
                Player.displayTopScores("src/highscore.txt");

                System.out.println("\nHigh Score Table for 2 Rank Matches:");
                Player.displayTopScores("src/highscore_2.txt");

                System.out.println("\nHigh Score Table for 3 Rank Matches:");
                Player.displayTopScores("src/highscore_3.txt");

                System.out.println("\nHigh Score Table for 4 Rank Matches:");
                Player.displayTopScores("src/highscore_4.txt");
            }

            String viewReplay = readYesNo(keyboard, "\nView the replay? (y/n): ");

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

            playAgain = readYesNo(keyboard, "\nWould you like to play again? (y/n): ");

        } while (playAgain.equals("y"));

        System.out.println("\n*****************************");
        System.out.println("*** Thank You For Playing ***");
        System.out.println("*****************************");

        keyboard.close();
    }
}