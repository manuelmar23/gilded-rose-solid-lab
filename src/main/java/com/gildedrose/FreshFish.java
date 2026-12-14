package com.gildedrose;

final class FreshFish extends ShelfItem {
    FreshFish(Item item) {
        super(item);
    }

    @Override
    void updateQuality() {
        if (expired()) {
            item.quality = 0;
        } else {
            decreaseQuality(3);
        }
    }
}
