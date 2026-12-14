package com.gildedrose;

final class ConjuredItem extends ShelfItem {
    ConjuredItem(Item item) {
        super(item);
    }

    @Override
    void updateQuality() {
        decreaseQuality(expired() ? 4 : 2);
    }
}
