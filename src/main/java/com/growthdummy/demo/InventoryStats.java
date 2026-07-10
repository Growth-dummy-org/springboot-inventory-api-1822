package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 3). */
public final class InventoryStats {

    private InventoryStats() {
    }

    public static int count(List<Inventory> items) {
        return items == null ? 0 : items.size();
    }
}
