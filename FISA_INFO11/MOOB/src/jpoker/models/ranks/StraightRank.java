package jpoker.models.ranks;

import java.util.LinkedList;

import jpoker.models.Card;
import jpoker.models.CardValue;
import jpoker.models.hand.SortedHand;

public class StraightRank extends Rank {


    /** TODO
     * Part 3, question 8
     *
     * Attributes:
     *   - (static final) RANK_VALUE = 4000
     *   - straightCount = 5
     *
     * Constructor:
     *   + StraightRank()
     *   + StraightRank(int straightCount)
     *
     *
     * Methods:
     *   + @Override getValue() -> return RANK_VALUE
     *   + @Override getName() -> return "Straight"
     *
     *   + @Override matches(SortedHand hand)
     *        . Idea: verify that there is a straight of 5 cards in hand. You can use an intermediate LinkedList<Card> variables and their pop() function in the algorithm.
     *                also, remember that you have useful methods from the Card and CardValue classes (next(), getValue())
     *        . Return a new RankMatch
     *             § rank: this
     *             § value: the value of the rank (RANK_VALUE) that is matched + the sum of the CardValue of each card in the straight
     *                       [WARNING : if Ace is match, its cardValue should be CardValue.values().length + 1 because Ace is most powerful card]
     *             § name: this.getName()
     *             § matchedCards: the cards that are concerned by the match with the rank (the cards of the straight), you should have already computed it in the algorithm process
    */

}
