package jpoker.models.hand;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import jpoker.models.Card;
import jpoker.models.ranks.Rank;
import jpoker.models.ranks.RankMatch;

import jpoker.models.ranks.PairRank;
import jpoker.models.ranks.ThreeOfKindRank;
import jpoker.models.ranks.FourOfKindRank;

/** TODO
 * Part 2, question 4
 * Complete this file with the code of the RankedHand class, according to the given class diagram
 *
 * Attributes:
 *   - DEFAULT_RANKS_TYPE: static variable to store list of all possible ranks for poker hands (we will define the concrete classes for each categories of poker hand in Part 3, list is empty list          *                         for  the moment)
 *   - ranks             : list of all possible ranks that will be initialized to DEFAULT_RANKS_TYPE
 *   - rankMatch         : stores the best matched rank for the instance of SortedHand
 *
 *
 * Methods:
 *   + RankedHand(Hand hand): constructor that calls  RankedHand(Hand h, List<Rank> l) where l is DEFAULT_RANKS_TYPE.
 *
 *   + RankedHand(Hand h, List<Rank> l): 1) call the constructor of mother class parametrized by Hand h
 *                                       2) set this.ranks to l and sort it in reverse order (see API Comparator.reverseOrder() to sort and Collectors.toList() to cast into a list)
 *                                          We want to have the ranks sorted from strongest to weakest for convenience (see computeRankMatch method)
 *
 *   + RankMatch getRankMatch(): if this.rankMatch is null, then initialize it with computeRankMatch. Then returns this.rankMatch
 *
 *   + String getName(): return the name of rankMatch (use getters to get both)
 *
 *   + @Override void addCard(Card... cards): calls addCard(Cards...) method of mother class with cards. Set rankMatch to null.
 *
 *   + @Override void addCards(Collection<Card> cards): calls addCards(Collection<Card>) method of mother class. Set rankMatch to null.
 *
 *   + @Override int compareTo(Hand h): what we want here is to use the compareTo methode of RankMatch to evaluate this and h
 *                                      1) declare a new RankedHand rh from Hand h with RankedHand(Hand h_, List<Rank> l) constructor where h_=h and l=this.ranks
 *                                      2) use the compareTo method of rankMatch (use a getter to access it) with the rankMatch of the new RankedHand rh (use getters here also). Store the results *                                         in an into
 *                                      3) if results is 0, then we have two hands of same strength. So we need to compare the Hand with the number values of the card. So we return the call of   *                                         compareTo of the mother class (Hand here) with Hand h
 *                                      4) return result
 *
 *   - RankMatch computeRankMatch(): iterate over each Rank r in this.ranks (remember that the ranks are sorted from strongest to weakest one)
 *                                      1) call r.matches(this). If return value of matches method call is null, pass to the next Rang in this.ranks
 *                                      2) if not, return the RankMatch returned by matches method call (it is the strongest possible as the ranks are sorted)
*/


public class RankedHand extends SortedHand {

    private static final List<Rank> DEFAULT_RANKS_TYPE = List.of(new PairRank(), new ThreeOfKindRank(), new FourOfKindRank());

    private List<Rank> ranks;
    private RankMatch rankMatch;

    public RankedHand(Hand hand) {
        this(hand, DEFAULT_RANKS_TYPE);
    }

    public RankedHand(Hand h, List<Rank> l) {
        super(h);
        // strongest rank first, so computeRankMatch returns the best match
        this.ranks = l.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
    }

    public RankMatch getRankMatch() {
        if (this.rankMatch == null) {
            this.rankMatch = computeRankMatch();
        }
        return this.rankMatch;
    }

    public String getName() {
        return getRankMatch().getName();
    }

    @Override
    public void addCard(Card... cards) {
        super.addCard(cards);
        this.rankMatch = null;
    }

    @Override
    public void addCards(Collection<Card> cards) {
        super.addCards(cards);
        this.rankMatch = null;
    }

    @Override
    public int compareTo(Hand h) {
        RankedHand rh = new RankedHand(h, this.ranks);
        int result = this.getRankMatch().compareTo(rh.getRankMatch());
        if (result == 0) {
            return super.compareTo(h);
        }
        return result;
    }

    private RankMatch computeRankMatch() {
        for (Rank r : this.ranks) {
            RankMatch match = r.matches(this);
            if (match != null) {
                return match;
            }
        }
        return null;
    }
}
