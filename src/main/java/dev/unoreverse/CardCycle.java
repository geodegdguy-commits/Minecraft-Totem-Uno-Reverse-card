package dev.unoreverse;

public final class CardCycle {
    private static final String[] COLORS = {"red", "blue", "green", "yellow"};

    /** The color showing right now; changes every 3 seconds. */
    public static String current() {
        return COLORS[(int) ((System.currentTimeMillis() / 3000) % COLORS.length)];
    }
}
