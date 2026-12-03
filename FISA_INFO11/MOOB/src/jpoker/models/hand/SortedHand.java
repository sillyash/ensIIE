package jpoker.models.hand;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import jpoker.models.Card;
import jpoker.models.CardColor;
import jpoker.models.CardValue;

public class SortedHand extends Hand {

    /** Two additional attributes to store cards sorted by colors and values
     * byColor is a HashMap where key=cardColor and value is the list of card of this color in the Hand
     * byValue is a HashMap where key=cardValue and value is the list of card of this value in the Hand
    */
    private Map<CardColor, List<Card>> byColor = new HashMap<>();
    private Map<CardValue, List<Card>> byValue = new HashMap<>();


    /** Default constructor for SortedHand
     * Call the one of mother class with super()
    */
    public SortedHand() {
        super();
    }

    /** Parametrized constructor with a size
     * Call the one of the mother class
    */
    public SortedHand(int size) {
        super(size);
    }

    /** Parametrized constructor with a collection of cards
     * Call the one of the mother class to intialize a SortedHand of good size
     * then call addCards to store the cards in this.cards and in Map bycolor and Map byvalue
    */
    public SortedHand(Collection<Card> cards) {
        this(cards.size());
        addCards(cards);
    }

    /** Parametrized constructor with a Hand h
     * Call the one of the mother class to intialize a SortedHand of same size as Hand h
     * then call addCards to store the cards in this.cards and in Map bycolor and Map byvalue
    */
    public SortedHand(Hand h) {
        this(h.size());
        addCards(h.getCards());
    }

    /** Override of method addCards(Collection<Card> cards_) of class Hand
     * The idea here is:
     *  - call the addCards of Hand with super to add the cards of Collection<Card> cards_ to this.cards
     *  - then for each card c in cards_:
     *     + add it to byColor HashMap (verify if color key already in the HashMap byColor with putIfAbsent). Use get() method of the API to access the list of concerned color in the map
     *     + add it to byValue HashMap (verify if value key already in the HashMap byValue with putIfAbsent). Use get() method of the API to access the list of concerned value in the map
    */
    @Override
    public void addCards(Collection<Card> cards) {
        super.addCards(cards);

        for (Card card : cards) {
            CardColor col = card.getColor();
            CardValue val = card.getValue();

            byColor.putIfAbsent(col, new ArrayList<>());
            byValue.putIfAbsent(val, new ArrayList<>());

            byColor.get(col).add(card);
            byValue.get(val).add(card);
        }
    }

   /**
     * Get cards by value
     * Return the list of cards in the Hand of a given value
     * You must use the byValue HashMap that already stores cards by values
     * If no card of this value, return an empty list (cf Collections documentation)
    */
    public List<Card> getCards(CardValue value) {
        return byValue.getOrDefault(value, Collections.emptyList());
    }

    /**
     * Get cards by color
     * Return the list of cards in the Hand of a given color
     * You must use the byColor HashMap that already stores cards by colors
     * If no card of this color, return an empty list (cf Collections documentation)
    */
    public List<Card> getCards(CardColor color) {
        return byColor.getOrDefault(color, Collections.emptyList());
    }


    /** Method to return the card with highest value
     *  WARNING if there is an Ace [value of Ace is 1 (cf CardValue.java)], you must return Ace (it is the strongest card value).
     * Suggestion:
     * - sort this.cards -> you can use sorted(Comparator.reverseOrder()) to sort this.cards by increasing value of Card (remember that Hand implements Comparable)
     * - look if there is an Ace and return the first Ace card you find
     * - if none, return the last sorted card
    */
    public Card getHighestCard() {
        ArrayList<Card> cards = new ArrayList<>(getCards());
        cards.sort(Comparator.reverseOrder());

        if (cards.getLast().getValue() == CardValue.ACE) {
            return cards.getLast();
        }

        return cards.getFirst();
    }

    /** Method to return the card with lowest value
     *  WARNING if there is an Ace [value of Ace is 1 (cf CardValue.java)], you must NOT return Ace (it is the strongest card value).
     * Suggestion:
     * - sort this.cards
    */
    public Card getLowestCard() {
        ArrayList<Card> cards = new ArrayList<>(getCards());
        cards.sort(Comparator.naturalOrder());

        ArrayList<Card> cardsWhitoutAces = new ArrayList<>(cards);
        cardsWhitoutAces.removeIf(card -> card.getValue() == CardValue.ACE);

        // Only Aces were in the hand
        if (cardsWhitoutAces.isEmpty()) {
            return cards.getFirst();
        }

        return cardsWhitoutAces.getFirst();
    }
}
