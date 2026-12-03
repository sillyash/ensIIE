package jpoker.models.ranks;

import java.util.List;

import jpoker.models.Card;

/**
 * RankMatch: result of matching a hand against a Rank.
 * value = rank value + a card value used to break ties between same ranks.
 */
public class RankMatch implements Comparable<RankMatch> {
    private final String name;
    private final int value;
    private Rank rank;
    private List<Card> matchedCards;

    public RankMatch(Rank rank, int value, String name, List<Card> matchedCards) {
        this.rank = rank;
        this.value = value;
        this.name = name;
        this.matchedCards = matchedCards;
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }

    /** The type is the name of the matched hand */
    public String getType() {
        return getName();
    }

    public Card[] getMatchedCards() {
        return matchedCards.toArray(new Card[0]);
    }

    @Override
    public int compareTo(RankMatch m) {
        return Integer.compare(getValue(), m.getValue());
    }
}
