import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RankMatchTest {
    @Test
    public void testNumOfPlayers() {
        RankMatch rankMatch = new RankMatch();
        rankMatch.numOfPlayers(6);
        assertEquals(false, rankMatch.numOfPlayers() == 6);
    }
}