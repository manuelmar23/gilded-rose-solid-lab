package com.gildedrose;

class GildedRose {
    Item[] items;
    private final EmailSender sender;

    public GildedRose(Item[] items) {
        this(items, new EmailSender());
    }

    GildedRose(Item[] items, EmailSender sender) {
        this.items = items;
        this.sender = sender;
    }

    public void updateQuality() {
        for (Item item : items) {
            int previousQuality = item.quality;
            ShelfItems.of(item).endOfDay();
            if (previousQuality > 0 && item.quality == 0) {
                sender.send("allison@gildedrose.inn", "Shelf alert", item.name);
            }
        }
    }
}
