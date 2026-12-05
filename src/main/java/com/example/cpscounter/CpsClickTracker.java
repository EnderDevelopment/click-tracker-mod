package com.example.cpscounter;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/**
 * Tracks raw click timestamps per logical click type and computes CPS.
 * Click types are user-defined: each config entry maps a physical mouse
 * button (0 = left, 1 = right, 2 = middle, 3..8 = extra buttons) plus an
 * optional modifier mask to a named click type shown on the HUD.
 */
public final class CpsClickTracker {
    private CpsClickTracker() {
    }

    private static final int WINDOW_MS = 1000;

    private static final Deque<Long> leftClicks = new ArrayDeque<>();
    private static final Deque<Long> rightClicks = new ArrayDeque<>();

    private static boolean shouldRender;

    public static void init() {
        // Register on the client event bus from the client entrypoint.
    }

    public static void recordClick(int button, int modifiers) {
        long now = System.currentTimeMillis();
        for (CpsConfig.ClickType type : CpsConfig.get().clickTypes) {
            if (type.button != button) {
                continue;
            }
            if ((modifiers & type.requiredModifiers) != type.requiredModifiers) {
                continue;
            }
            recordLeft(type);
            recordRight(type);
            return;
        }
    }

    private static void recordLeft(CpsConfig.ClickType type) {
        if (type.countsAsLeft) {
            leftClicks.addLast(System.currentTimeMillis());
        }
    }

    private static void recordRight(CpsConfig.ClickType type) {
        if (type.countsAsRight) {
            rightClicks.addLast(System.currentTimeMillis());
        }
    }

    public static boolean shouldRender() {
        return shouldRender;
    }

    public static String hudText() {
        CpsConfig config = CpsConfig.get();
        prune(System.currentTimeMillis());
        StringBuilder sb = new StringBuilder();
        for (CpsConfig.ClickType type : config.clickTypes) {
            if (!type.visible) {
                continue;
            }
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(type.label).append(": ").append(cpsOf(type.countsAsLeft ? leftClicks : rightClicks));
        }
        shouldRender = sb.length() > 0;
        return sb.toString();
    }

    public static int leftCps() {
        return cpsOf(leftClicks);
    }

    public static int rightCps() {
        return cpsOf(rightClicks);
    }

    private static int cpsOf(Deque<Long> clicks) {
        long cutoff = System.currentTimeMillis() - WINDOW_MS;
        int count = 0;
        for (long t : clicks) {
            if (t >= cutoff) {
                count++;
            }
        }
        return count;
    }

    private static void prune(long now) {
        long cutoff = now - WINDOW_MS;
        prune(leftClicks, cutoff);
        prune(rightClicks, cutoff);
    }

    private static void prune(Deque<Long> clicks, long cutoff) {
        Iterator<Long> it = clicks.iterator();
        while (it.hasNext()) {
            if (it.next() < cutoff) {
                it.remove();
            } else {
                break;
            }
        }
    }
}
