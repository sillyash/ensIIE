package jpoker.models.hand;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import jpoker.models.Card;


public class Hand implements Iterable<Card>, Comparable<Hand> {

    public static final int DEFAULT_SIZE = 5;

    protected final List<Card> cards;


    /** Default constructor
     * Calls the constructor Hand(int size) with DEFAULT_SIZE
    */
    public Hand() {
        this(DEFAULT_SIZE);
    }

    /** Constructor that creates a new instance of Hand with a fixed size
     * Instantiate this.cards with a new ArrayList of size size
    */
    public Hand(int size) {
        this.cards = new ArrayList<>(size);
    }

    /** Constructor that creates a new instance of Hand from a collection of cards
     * Instantiate this.cards with a new ArrayList from cards
    */
    public Hand(Collection<Card> cards) {
        this.cards = new ArrayList<>(cards);
    }

    /** Method to return the set of cards of the hand
     * returns a new ArrayList from this.cards
    */
    public List<Card> getCards() {
        return new ArrayList<>(cards);
    }

    /** Method to return the size of this.cards
    */
    public int size() {
        return cards.size();
    }

    /** Method that adds an array of cards to this.cards
     * Calls the below method addCards by castins Card... cards into a collection
     * Suggestion: use Arrays.asList for the cast
    */
    public void addCard(Card... cards) {
        this.addCards(Arrays.asList(cards));
    }

    public void addCards(Collection<Card> cards) {
        this.cards.addAll(cards);
    }

    @Override
    public Iterator<Card> iterator() {
        return this.cards.iterator();
    }

    @Override
    public int compareTo(Hand h) {
        return this.toNumber() - h.toNumber();
    }

    /** Return the value of the hand by summing the number value of each card
    */
    private int toNumber() {
        return this.cards.stream()
                .map(c -> c.getValue().numberValue())
                .reduce(0, Integer::sum);
    }


    public String toString() {
        return this.getCards().stream().map(Card::getSymbol).collect(Collectors.joining(", "));
    }
}
