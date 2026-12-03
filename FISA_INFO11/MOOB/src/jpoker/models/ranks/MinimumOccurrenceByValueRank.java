package jpoker.models.ranks;

import java.util.Comparator;

import jpoker.models.Card;
import jpoker.models.CardValue;
import jpoker.models.hand.SortedHand;

public class MinimumOccurrenceByValueRank extends Rank {
    private int occurrences;

    public MinimumOccurrenceByValueRank(int occurrences) {
        this.occurrences = occurrences;
    }

    @Override
    public String getName() {
        return String.format("At least %s");
    }

    @Override
    public int getValue() {
        return 0;
    }

    @Override
    public RankMatch matches(SortedHand hand) {
        /** TODO
         * Part 3, question 1
         * You must write a code that check if there is a cardValue in the hand that appears at least occurences times
         * Remember that you have getValue() method from Card class, and getCards(cardValue v) from Hand class
         *
         * If no cardValue has such property in hand, return null.
         *
         * Else, you must construct and return a new RankMatch at the end. The parameters of the constructor are
         *  1) this (that is, the rank calling matches)
         *  2) this.getValue() + the cardValue that is concerned by the occurences (in order to be able to give a strongest value if it is an Ace rather than a 2 card value)
         *                     [WARNING : if Ace is match, its cardValue should be CardValue.values().length + 1 because Ace is most powerful card]
         *  3) String.join(" of ", getName(), matchedCards.get(0).getValue().getName()) where matchedCards is the matched cards for this rank (that is,  the cards from hand with the cardValue     *                                                                                                                                     that has >= occurences )
         *  4) matchedCards
        */

        for (CardValue cv : CardValue.values()) {
            int occ = hand.getCards(cv).size();
        }
    }
}
