package jpoker.models;

import java.util.Objects;

/**
 * Class that models cards of a poker game
 * Implements Comparable to get compareTo(Card) and equals(Object) methods
 */
public class Card implements Comparable<Card> {
    private CardColor color;
    private CardValue value;

    public Card(CardColor color, CardValue value) {
        this.color = color;
        this.value = value;
    }

    /**
     * Function to compare the value of two cards
     */
    @Override
    public int compareTo(Card other) {
        return Integer.compare(this.getValue().numberValue(), other.getValue().numberValue());
    }

    /**
     * Function that check if color and value of a card are the same
     */
    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Card)) {
            return false;
        }

        Card card = (Card) other;

        return Objects.equals(this.color, card.color) && Objects.equals(this.value, card.value);
    }

    @Override
    public String toString() {
        return this.getSymbol();
    }

    public CardValue getValue() {
        return value;
    }

    public CardColor getColor() {
        return color;
    }

    public String getName() {
        return String.format("%s of %s", this.getValue().getName(), this.getColor().getName());
    }

    public String getSymbol() {
        return String.format("%2s%s", this.getValue().getSymbol(), this.getColor().getSymbol());
    }
}
