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
import jpoker.models.hand.RankedHand;
import jpoker.utils.ConsoleColors;

public class App implements Runnable {

    private static final Map<CardColor, Function<String, String>> CARD_COLORS = new HashMap<>();
    static {
        CARD_COLORS.put(CardColor.CLUB, Function.identity());
        CARD_COLORS.put(CardColor.HEART, ConsoleColors::red);
        CARD_COLORS.put(CardColor.SPADE, Function.identity());
        CARD_COLORS.put(CardColor.SQUARE, ConsoleColors::red);
    }

    private void printHands(List<? extends RankedHand> hands) {
        hands.stream().sorted(Comparator.reverseOrder())
                .forEach(this::printHand);
    }

    private void printHand(RankedHand hand) {
        System.out.println(String.format("( %s ) : %s",
                hand.getCards().stream()
                        .map(c -> CARD_COLORS.get(c.getColor()).apply(c.getSymbol()))
                        .collect(Collectors.joining(", ")),
                hand.getName()));
    }

    public static void main(String[] args) {
        new App().run();

    }

    @Override
    public void run() {

        printHands(
                IntStream.range(0, 100000)
                        .mapToObj(i -> new Deck().shuffle().drawHand(7))
                        .map(h -> new RankedHand(h))
                        .filter(distinctByKey(h -> h.getRankMatch().getType()))
                        .collect(Collectors.toList()));
    }

    public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }
}
