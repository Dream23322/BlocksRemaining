package com.blocksremaining;

import java.util.function.IntFunction;

/** The count is based on client-side inventory stacks, not world blocks. */
final class BlockCounter {
    record Stack(boolean block, Object item, int metadata, int count) {}

    static int count(int scope, boolean selectedOnly, Stack held, IntFunction<Stack> slots) {
        if (scope == 2) return valid(held) ? held.count() : 0;

        int total = 0;
        int slotsToCheck = scope == 1 ? 9 : 36;
        for (int i = 0; i < slotsToCheck; i++) {
            Stack stack = slots.apply(i);
            if (!valid(stack)) continue;
            if (selectedOnly && (!valid(held) || stack.item() != held.item() || stack.metadata() != held.metadata())) continue;
            total += stack.count();
        }
        return total;
    }

    private static boolean valid(Stack stack) {
        return stack != null && stack.block() && stack.count() > 0;
    }
}
