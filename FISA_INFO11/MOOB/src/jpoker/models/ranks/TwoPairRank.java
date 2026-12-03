package jpoker.models.ranks;

import java.util.ArrayList;
import java.util.Arrays;

import jpoker.models.Card;
import jpoker.models.CardValue;
import jpoker.models.hand.SortedHand;

public class TwoPairRank extends Rank {
    /** TODO
     * Part 3, question 6
     *
     * Attribute:
     *   - (static final) RANK_VALUE = 2000
     *
     * Methods:
     *   + @Override getValue() -> return RANK_VALUE
     *   + @Override getName() -> return "Double Pairs"
     *
     *   + @Override matches(SortedHand hand)
     *        . Idea: verify if there is at least a pair, otherwise return null (use the RankMatch return by the matches method of a PairRank)
     *                if there is, then remove the card of the first pair and repeat the same process to find a second pair, if there is one. if not, return null
     *        . Return a new RankMatch
     *             § rank: the rank matched
     *             § value: the value of the rank that is matched + the cardValue of the highest pair found
     *               [WARNING : if Ace is match, its cardValue should be CardValue.values().length + 1 because Ace is the most powerful card]
     *             § name: description of the rank under the format "Two Pair (s1 & s1)" where s1 is the cardValue of the first pair and s2 the one of the second pair
     *             § matchedCards: the cards that are concerned by the match with the rank (the cards of the two pairs)
    */






}
