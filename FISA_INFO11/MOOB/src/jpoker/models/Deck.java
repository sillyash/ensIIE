package jpoker.models;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import jpoker.models.hand.Hand;

public class Deck implements Pickable<Card>, Iterable<Card> {

    private LinkedList<Card> cards;

    public Deck() {
        this.cards = new LinkedList<>(CardsFactory.INSTANCE.create(
                Arrays.asList(CardValue.values()),
                Arrays.asList(CardColor.values())));
    }

    public Deck(List<Card> cards) {
        this.cards = new LinkedList<>(cards);
    }

    public Deck shuffle() {
        Collections.shuffle(this.cards);
        return this;
    }


    /** Method to pick a card from the deck
     * picks the "top" one = first one in the collection
    */
    public Card pick() {
        return this.cards.pop();
    }

    /** Method th pick nb cards from the deck
     * uses pick() method nb times
    */
    public List<Card> pick(int nb) {
        return IntStream.range(0, nb)
                .mapToObj((_i) -> this.pick())
                .collect(Collectors.toList());
    }


    /** Draw from the deck a hand for the deck
     * by default, size is DEFAULT_SIZE (defined in src/models/hand/Hand.java)
    */
    public Hand drawHand() {
        return this.drawHand(Hand.DEFAULT_SIZE);
    }

    /** Method to draw from the deck size cards to create a poker hand
    */
    public Hand drawHand(int size) {
        return new Hand(pick(size));
    }

    /** Draw nb hands from default size from the deck
     * Uses below drawHands method with DEFAULT_SIZE hand size
    */
    public List<Hand> drawHands(int nb) {
        return this.drawHands(nb, Hand.DEFAULT_SIZE);
    }

    /** Method to draw nb hands of size size from the deck
     * Us drawHand(size) method
    */
    public List<Hand> drawHands(int nb, int size) {
        return IntStream.range(0, nb)
                .mapToObj((_i) -> drawHand(size))
                .collect(Collectors.toList());
    }

    @Override
    public Iterator<Card> iterator() {
        return this.cards.iterator();
    }
}
