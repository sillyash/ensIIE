package jpoker;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import jpoker.models.CardColor;
import jpoker.models.Deck;
import jpoker.models.hand.Hand;
import jpoker.utils.ConsoleColors;

public class App_part1 implements Runnable {

    private static final Map<CardColor, Function<String, String>> CARD_COLORS = new HashMap<>();
    static {
        CARD_COLORS.put(CardColor.CLUB, Function.identity());
        CARD_COLORS.put(CardColor.HEART, ConsoleColors::red);
        CARD_COLORS.put(CardColor.SPADE, Function.identity());
        CARD_COLORS.put(CardColor.SQUARE, ConsoleColors::red);
    }

    private void printHands(List<Hand> hands) {
        hands.stream().forEach(this::printHand);
    }

     private void printHand(Hand hand) {
        System.out.println(String.format(" %s ",
                hand.getCards().stream()
                        .map(c -> CARD_COLORS.get(c.getColor()).apply(c.getSymbol()))
                        .collect(Collectors.joining(", ")),
                hand.toString()));
    }

    public static void main(String[] args) {
        new App_part1().run();

    }

    @Override
    public void run() {

        printHands(
                IntStream.range(0, 10)
                        .mapToObj(i -> new Deck().shuffle().drawHand(7))
                        .collect(Collectors.toList()));
    }

}
