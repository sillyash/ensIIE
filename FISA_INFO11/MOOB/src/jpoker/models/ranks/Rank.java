package jpoker.models.ranks;

import jpoker.models.hand.SortedHand;

/**
 * Rank: abstract category of poker hand (pair, flush, ...).
 * Concrete ranks (Part 3) give a name, a base value, and a way to test a hand.
 */
public abstract class Rank implements Comparable<Rank> {

    public abstract String getName();

    public abstract int getValue();

    /** Difference between the value of this and the value of rank */
    @Override
    public int compareTo(Rank rank) {
        return this.getValue() - rank.getValue();
    }

    /** Returns a RankMatch if the hand matches this rank, null otherwise */
    public abstract RankMatch matches(SortedHand hand);
}
