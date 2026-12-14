package com.gildedrose;

abstract class ShelfItem {
    protected final Item item;

    ShelfItem(Item item) {
        this.item = item;
    }

    void endOfDay() {
        updateQuality();
        item.sellIn--;
    }

    abstract void updateQuality();

    protected boolean expired() {
        return item.sellIn <= 0;
    }

    protected void increaseQuality(int amount) {
        item.quality = Math.min(50, item.quality + amount);
    }

    protected void decreaseQuality(int amount) {
        item.quality = Math.max(0, item.quality - amount);
    }
}
