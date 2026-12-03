package jpoker.models.ranks;

import jpoker.models.hand.SortedHand;

public class StraightFlushRank extends Rank {

    /** TODO
     * Part 3, question 9
     *
     * Attributes:
     *   - (static final) RANK_VALUE = 8000
     *
     *
     * Methods:
     *   + @Override getValue() -> return RANK_VALUE
     *   + @Override getName() -> return "Straight Flush"
     *
     *   + @Override matches(SortedHand hand)
     *        . Idea: test if there is at the same time a FlushRank and a StraightRank. Use a the matches function of a new instance of these two ranks. If any of them is not in the hand, return *                null
     *        . Return a new RankMatch
     *             § rank: this
     *             § value: the value of the rank (RANK_VALUE)
     *             § name: this.getName()
     *             § matchedCards: the cards of the hand
    */
}
