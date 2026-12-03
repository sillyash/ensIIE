package jpoker.models.ranks;

import jpoker.models.CardValue;
import jpoker.models.hand.SortedHand;

public class RoyalStraightFlushRank extends Rank {

    /** TODO
     * Part 3, question 9
     *
     * Attributes:
     *   - (static final) RANK_VALUE = 9000
     *
     *
     * Methods:
     *   + @Override getValue() -> return RANK_VALUE
     *   + @Override getName() -> return "Royal Straight Flush"
     *
     *   + @Override matches(SortedHand hand)
     *        . Idea: verify if there is a match with StraightFlushRank or not. If not, return null. If yes, check if there is a king or not in the hand. If no, return null. else you have a
     *                Royal Straight Flush!
     *        . Return a new RankMatch
     *             § rank: this
     *             § value: the value of the rank (RANK_VALUE)
     *             § name: this.getName()
     *             § matchedCards: the cards of the hand
    */
}
