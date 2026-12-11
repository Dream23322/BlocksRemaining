package com.blocksremaining;

final class Thresholds {
    enum Color { NORMAL, YELLOW, RED }

    static Color color(int blocks, boolean yellowEnabled, int yellowBelow, boolean redEnabled, int redBelow) {
        if (redEnabled && blocks < redBelow) return Color.RED;
        if (yellowEnabled && blocks < yellowBelow) return Color.YELLOW;
        return Color.NORMAL;
    }

    static boolean visible(int blocks, boolean hideWhenEmpty, boolean onlyShowBelow, int showBelow) {
        return (!hideWhenEmpty || blocks > 0) && (!onlyShowBelow || blocks < showBelow);
    }
}
