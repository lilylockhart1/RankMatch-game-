import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.io.TempDir;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class RankMatchTest {

    @Test
    void cardStoresAndDisplaysRankAndSuit() {
        Card card = new Card("Queen", "Hearts");

        assertEquals("Queen", card.getRank());
        assertEquals("Hearts", card.getSuit());
        assertEquals("Dealt: Queen of Hearts", card.toString());
        assertEquals(13, Card.RANKS.length);
        assertEquals(4, Card.SUITS.length);
    }

    @Test
    void playerCalculatesScoreAndRejectsZeroMatches() {
        Player player = new Player("Alex");

        assertEquals(2.5, player.calculateFinalScore(10, 5, 2), 0.000001);
        assertEquals(2.5, player.getFinalScore(), 0.000001);
        assertThrows(IllegalArgumentException.class,
                () -> player.calculateFinalScore(1, 2, 0));
    }

    @Test
    void deckDealsAll52UniqueCardsThenRunsOut() {
        Deck deck = new Deck();
        Set<String> dealtCards = new HashSet<>();

        for (int i = 0; i < 52; i++) {
            Card card = deck.deal();
            assertNotNull(card);
            dealtCards.add(card.getRank() + " of " + card.getSuit());
        }

        assertEquals(52, dealtCards.size());
        assertNull(deck.deal());
    }

    @Test
    void computerChoosesValidTurnValues() {
        Player computer = new Player("Computer");

        for (int i = 0; i < 50; i++) {
            computer.chooseComputerTurn();

            assertTrue(Arrays.asList(Card.RANKS).contains(computer.getTargetRank()));
            assertTrue(computer.getRequiredMatches() >= 2
                    && computer.getRequiredMatches() <= 4);
            assertTrue(computer.getGuessNumber() >= 1
                    && computer.getGuessNumber() <= 52);
        }
    }

    @Test
    void displayTopScoresHandlesMissingAndMalformedFiles(@TempDir Path tempDir) throws Exception {
        Path missingFile = tempDir.resolve("missing.txt");
        assertDoesNotThrow(() -> Player.displayTopScores(missingFile.toString()));

        Path scoreFile = tempDir.resolve("scores.txt");
        Files.write(scoreFile, List.of(
                "Lily - 18.0",
                "BrokenLineWithoutScore",
                "Callum - notANumber",
                "Sam - 1.5"
        ));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(out));
        try {
            Player.displayTopScores(scoreFile.toString());
        } finally {
            System.setOut(originalOut);
        }

        String output = out.toString();
        assertTrue(output.contains("Sam - 1.5"));
        assertTrue(output.contains("Lily - 18.0"));
        assertFalse(output.contains("BrokenLineWithoutScore"));
    }

    @Test
    void turnRecordStoresScoreAndDisplaysReplay() {
        ArrayList<Card> cards = new ArrayList<>(List.of(
                new Card("4", "Clubs"),
                new Card("King", "Spades"),
                new Card("King", "Hearts")
        ));
        TurnRecord record = new TurnRecord("Adrian", "King", 2, 5, cards, 3, 1.0);

        assertEquals(1.0, record.getFinalScore(), 0.000001);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(out));
        try {
            record.displayReplay();
        } finally {
            System.setOut(originalOut);
        }

        String output = out.toString();
        assertTrue(output.contains("Adrian"));
        assertTrue(output.contains("King"));
        assertTrue(output.contains("1.0"));
    }


}