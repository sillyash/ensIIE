package jpoker.utils;


/* Style class used for App printing */
public class ConsoleColors {

    public static final String RESET = "\033[0m"; // Text Reset

    private ConsoleColors() {
    }

    // Regular Colors
    public static String black(String text) {
        return String.format("\033[0;30m%s%s", text, RESET);
    };

    public static String red(String text) {
        return String.format("\033[0;31m%s%s", text, RESET);
    };

    public static String green(String text) {
        return String.format("\033[0;32m%s%s", text, RESET);
    };

    public static String yellow(String text) {
        return String.format("\033[0;33m%s%s", text, RESET);
    };

    public static String blue(String text) {
        return String.format("\033[0;34m%s%s", text, RESET);
    };

    public static String purple(String text) {
        return String.format("\033[0;35m%s%s", text, RESET);
    };

    public static String cyan(String text) {
        return String.format("\033[0;36m%s%s", text, RESET);
    };

    public static String white(String text) {
        return String.format("\033[0;37m%s%s", text, RESET);
    };
}
