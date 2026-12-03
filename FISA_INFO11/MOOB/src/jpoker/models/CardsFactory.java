package jpoker.models;

import java.util.ArrayList;
import java.util.List;



public enum CardsFactory {

    INSTANCE;

    /** Method to create a card game
    * Returns a list of cards of all possible colorCard/valueCard possible combinations
    */
    public List<Card> create(List<CardValue> values, List<CardColor> colors) {
        ArrayList<Card> cards = new ArrayList<>();

        for (CardColor color : colors) {
            for (CardValue value : values) {
                cards.add(new Card(color, value));
            }
        }

        return cards;
    }
}
