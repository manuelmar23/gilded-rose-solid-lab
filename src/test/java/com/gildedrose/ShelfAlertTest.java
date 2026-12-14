package com.gildedrose;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ShelfAlertTest {
    private final RecordingSender sender = new RecordingSender();

    @Test
    void alertsAllisonOnlyOnTheNightFishReachesZero() {
        Item fish = new Item("Fresh Fish", 5, 6);
        GildedRose inn = new GildedRose(new Item[] {fish}, sender);

        inn.updateQuality();
        assertTrue(sender.messages.isEmpty());
        inn.updateQuality();
        assertEquals(1, sender.messages.size());
        assertEquals("allison@gildedrose.inn", sender.messages.get(0).to());
        assertEquals("Fresh Fish", sender.messages.get(0).body());
        inn.updateQuality();
        assertEquals(1, sender.messages.size());
    }

    @Test
    void ignoresItemsAlreadyAtZero() {
        new GildedRose(new Item[] {new Item("Vest", 1, 0)}, sender).updateQuality();
        assertTrue(sender.messages.isEmpty());
    }

    @Test
    void alertsForEachNewlyWorthlessItemInMixedInventory() {
        Item[] items = {
            new Item("Vest", 2, 1),
            new Item("Aged Brie", 3, 10),
            new Item("Fresh Fish", 0, 40),
            new Item("Conjured Cookie", 2, 2)
        };
        new GildedRose(items, sender).updateQuality();
        assertEquals(List.of("Vest", "Fresh Fish", "Conjured Cookie"),
                sender.messages.stream().map(RecordingSender.Message::body).toList());
    }
}
