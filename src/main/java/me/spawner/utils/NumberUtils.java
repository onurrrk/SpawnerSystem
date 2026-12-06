package me.spawner.utils;

public final class NumberUtils {
    public static final String[] DEFAULT_SUFFIXES = {"", "K", "M", "B", "T"};

    private NumberUtils() {
    }

    public static String compact(long value) {
        return compact(value, DEFAULT_SUFFIXES);
    }

    public static String compact(long value, String[] suffixes) {
        if (value < 0) {
            return "-" + compact(value == Long.MIN_VALUE ? Long.MAX_VALUE : -value, suffixes);
        }
        if (value < 1000) {
            return Long.toString(value);
        }
        int index = 0;
        long divisor = 1000L;
        while (index < suffixes.length - 1 && value / divisor >= 1000L) {
            divisor *= 1000L;
            index++;
        }
        long scaledTenths = value / (divisor / 10L);
        index++;
        long whole = scaledTenths / 10L;
        long tenth = scaledTenths % 10L;
        String suffix = suffixes[Math.min(index, suffixes.length - 1)];
        return tenth == 0 ? whole + suffix : whole + "." + tenth + suffix;
    }

    public static String seconds(int ticks) {
        long tenths = Math.max(0, ticks) * 10L / 20L;
        long whole = tenths / 10L;
        long tenth = tenths % 10L;
        return tenth == 0 ? Long.toString(whole) : whole + "." + tenth;
    }

    public static int percent(long value, long max) {
        if (max <= 0 || value <= 0) return 0;
        return (int) Math.min(100L, value * 100L / max);
    }
}
