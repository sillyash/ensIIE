package jpoker.models;

/** Enumeration that describes the 4 possible card colors in a poker game
 * 2 attributes (name and symbol as String) and getters/setter/constructor
*/
public enum CardColor {
    SPADE("Spade", "♠"),
    CLUB("Club", "♣"),
    SQUARE("Square", "♦"),
    HEART("Heart", "♥");

    private String name;
    private String symbol;

    CardColor(String name, String symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() {
        return this.name;
    }

    public String getSymbol() {
        return this.symbol;
    }
}
