package jpoker.models.ranks;

import java.util.ArrayList;
import java.util.Arrays;

import jpoker.models.Card;
import jpoker.models.CardValue;
import jpoker.models.hand.SortedHand;
import jpoker.models.ranks.PairRank;

public class FullHouseRank extends Rank {

    /** TODO
     * Part 3, question 9
     *
     * Attributes:
     *   - (static final) RANK_VALUE = 6000
     *
     *
     * Methods:
     *   + @Override getValue() -> return RANK_VALUE
     *   + @Override getName() -> return Full House"
     *
     *   + @Override matches(SortedHand hand)
     *        . Idea: First, test if hand matches a ThreeOfKind rank. If not, return null (cannot have Full House)
     *                Then prune the cards of the ThreeOfKind from hand, and check if the remaining cards matches a PairRanl
     *        . Return a new RankMatch
     *             § rank: this
     *             § value: the value of the rank (RANK_VALUE) + the card value of the cards in matchedCards
     *                      [WARNING : if Ace is match, its cardValue should be CardValue.values().length + 1 because Ace is most powerful card]
     *             § name: should be "s1 by s2 and s3" where s1=getname(), s2=cardValue of ThreeOfKind rank matched, and s3=cardValue of Pair rank matched
     *             § matchedCards: the cards that matches the ThreeOfKind and Pair ranks
    */
}
