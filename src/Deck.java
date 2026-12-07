import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    private ArrayList<Card> deck;
    private int currentIndex;

    public Deck() {
        deck = new ArrayList<>();
        for (String suit : Card.SUITS) {
            for (String rank : Card.RANKS) {
                deck.add(new Card(rank, suit));
            }
        }
        Collections.shuffle(deck);
        currentIndex = 0;
    }

    public Card deal() {
        if (currentIndex < deck.size()) {
            return deck.get(currentIndex++);
        } else {
            return null;
        }
    }
}