package com.gildedrose;

final class LegendaryItem extends ShelfItem {
    LegendaryItem(Item item) {
        super(item);
    }

    @Override
    void endOfDay() {
        // Legendary items never age.
    }

    @Override
    void updateQuality() {
        // Their quality is permanent.
    }
}
