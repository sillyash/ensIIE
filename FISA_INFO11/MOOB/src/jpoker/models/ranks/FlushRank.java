package jpoker.models.ranks;

import java.util.List;
import java.util.Optional;

import jpoker.models.Card;
import jpoker.models.hand.SortedHand;

public class FlushRank extends Rank {

    /** TODO
     * Part 3, question 7
     *
     * Attributes:
     *   - (static final) RANK_VALUE = 5000
     *   - minFlushCount = 5
     *
     * Constructor:
     *   + FlushRank()
     *   + FlushRank(int minFlushCount)
     *
     *
     * Methods:
     *   + @Override getValue() -> return RANK_VALUE
     *   + @Override getName() -> return "Flush"
     *
     *   + @Override matches(SortedHand hand)
     *        . Idea: map the cards in the hand by colors and look if there is a color with at least 5 cardd
     *        . Return a new RankMatch
     *             § rank: this
     *             § value: the value of the rank (RANK_VALUE) that is matched + the cardValue of the highest card in the hand [
     *                   WARNING : if Ace is matched, its cardValue should be CardValue.values().length + 1 because Ace is the most powerful card]
     *             § name: this.getName()
     *             § matchedCards: the cards that are concerned by the match with the rank (the cards of the flush)
    */
}
