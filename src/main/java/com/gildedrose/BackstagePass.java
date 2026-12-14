package com.gildedrose;

final class BackstagePass extends ShelfItem {
    BackstagePass(Item item) {
        super(item);
    }

    @Override
    void updateQuality() {
        if (expired()) {
            item.quality = 0;
        } else if (item.sellIn <= 5) {
            increaseQuality(3);
        } else if (item.sellIn <= 10) {
            increaseQuality(2);
        } else {
            increaseQuality(1);
        }
    }
}
