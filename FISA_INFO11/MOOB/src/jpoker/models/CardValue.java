package jpoker.models;

/**
* Describes the 13 possible card values in a poker game
* Strongest card value is ACE, lowest card value is TWO
*/
public enum CardValue {

    ACE(1, "ace", "A"),
    TWO(2, "two", "2"),
    THREE(3, "three", "3"),
    FOUR(4, "four", "4"),
    FIVE(5, "five", "5"),
    SIX(6, "six", "6"),
    SEVEN(7, "seven", "7"),
    HEIGHT(8, "height", "8"),
    NINE(9, "nine", "9"),
    TEN(10, "ten", "10"),
    JACK(11, "jack", "J"),
    QUEEN(12, "queen", "Q"),
    KING(13, "king", "K");

    private int value;
    private String name;
    private String symbol;

    CardValue(int value, String name, String symbol) {
        this.value = value;
        this.name = name;
        this.symbol = symbol;
    }

    public int numberValue() {
        return value;
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    public CardValue next() {
        // if king, loop over ace
        var nextIndex = this.ordinal() == CardValue.values().length - 1 ? 0 : this.ordinal() + 1;
        return CardValue.values()[nextIndex];
    }
}
