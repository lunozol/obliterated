package obliterated.stuff.utils;

public abstract class FormattingUtility {
    public static String italicString(String string) {
        return "\033[3m" + string + "\033[0m";
    }
}
