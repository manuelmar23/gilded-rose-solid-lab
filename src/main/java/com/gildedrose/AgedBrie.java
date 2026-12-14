package com.gildedrose;

final class AgedBrie extends ShelfItem {
    AgedBrie(Item item) {
        super(item);
    }

    @Override
    void updateQuality() {
        increaseQuality(expired() ? 2 : 1);
    }
}
