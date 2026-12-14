package com.gildedrose;

final class NormalItem extends ShelfItem {
    NormalItem(Item item) {
        super(item);
    }

    @Override
    void updateQuality() {
        decreaseQuality(expired() ? 2 : 1);
    }
}
