package com.gildedrose;

final class ShelfItems {
    private ShelfItems() {}

    static ShelfItem of(Item item) {
        return switch (item.name) {
            case "Aged Brie" -> new AgedBrie(item);
            case "Backstage passes to a TAFKAL80ETC concert" -> new BackstagePass(item);
            case "Sulfuras, Hand of Ragnaros" -> new LegendaryItem(item);
            case "Fresh Fish" -> new FreshFish(item);
            default -> item.name.startsWith("Conjured")
                    ? new ConjuredItem(item)
                    : new NormalItem(item);
        };
    }
}
