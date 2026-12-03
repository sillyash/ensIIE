package jpoker.models.ranks;

import java.util.List;

import jpoker.models.hand.SortedHand;

public class HighCardRank extends Rank {

    /** TODO
    * Part 3 question 4
    * Complete the code of the HighCardRank class
    * The matches(SortedHand h) method return a new RankMatch, following the same principle as before:
    *   1) get the highest value card from h (use a method from this class)
    *   2) create a new instance of RankMatch with its constructor where
    *        . the rank is this
    *        . the value is the RANK_VALUE + the cardValue of the highest card (use getter from Card class)
    *            [WARNING : if Ace is match, its cardValue should be CardValue.values().length + 1 because Ace is most powerful card]
    *        . the name will be the name of the highest card
    *        . matchedCards is a List containing the highestCard found
    */
}
