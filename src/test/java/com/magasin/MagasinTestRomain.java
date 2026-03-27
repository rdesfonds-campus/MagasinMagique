package com.magasin;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MagasinTestRomain {
//item normal
    @Test
    void itemNormal_qualityAndSellIn2days() {
        // 1. Créa d'un item normal dans le magasin
        Item item = new Item("baguette", 1, 10);
        Item[] items = new Item[]{ item };
        Magasin magasin = new Magasin(items);

        // 2. Test sur 2 jours
        magasin.updateQuality(); // jour 1
        magasin.updateQuality(); // jour 2

        // 3. Vérification
        assertEquals(-1, item.sellIn); // 1 -> 0 -> -1
        assertEquals(7, item.quality); // 10 -> 9 -> 7
    }

    @Test
    void normalItem_qualityNotNegative() {
        Item item = new Item("baguette", 5, 0);
        Item[] items = new Item[]{ item };
        Magasin magasin = new Magasin(items);

        magasin.updateQuality(); // 1 jour

        assertEquals(4, item.sellIn);
        assertEquals(0, item.quality); // reste à 0, ne descend pas sous 0
    }
    @Test
    void normalItem_expired_qualityNotNegative() {
        Item item = new Item("baguette", 0, 1);
        Item[] items = new Item[]{ item };
        Magasin magasin = new Magasin(items);

        magasin.updateQuality(); // 1 jour

        assertEquals(-1, item.sellIn);
        assertEquals(0, item.quality); // 1 -> 0, pas -1
    }
//Comté
    @Test
    void comte_qualityIncreasesByOne() {
        Item item = new Item("Comté", 5, 10);
            Item[] items = new Item[]{ item };
            Magasin magasin = new Magasin(items);

            magasin.updateQuality(); // 1 jour

            assertEquals(4, item.sellIn);
            assertEquals(11, item.quality);
        }

    @Test
    void comte_qualityfifty() {
        Item item = new Item("Comté", 5, 50);
        Item[] items = new Item[]{ item };
        Magasin magasin = new Magasin(items);

        magasin.updateQuality(); // 1 jour

        assertEquals(4, item.sellIn);
        assertEquals(50, item.quality);
    }
    @Test
    void comte_afterSellInStillIncreases() {
        Item item = new Item("Comté", 0, 10);
        Item[] items = new Item[]{ item };
        Magasin magasin = new Magasin(items);

        magasin.updateQuality(); // 1 jour

        assertEquals(-1, item.sellIn);
        // selon implémentation exacte ça peut être +1 ou +2, mais au minimum > 10 et <= 50
        // ici on suppose +1
        assertEquals(12, item.quality);
    }
    //Pass VIP
    @Test
    void passVip_sellineight() {
        Item item = new Item("Pass VIP Concert", 8, 10);
        Item[] items = new Item[]{ item };
        Magasin magasin = new Magasin(items);

        magasin.updateQuality(); // 1 jour

        assertEquals(7, item.sellIn);  // 8 -> 7
        assertEquals(12, item.quality); // 10 -> 12 (+2)
    }
    @Test
    void passVip_sellinthree() {
        Item item = new Item("Pass VIP Concert", 3, 10);
        Item[] items = new Item[]{ item };
        Magasin magasin = new Magasin(items);

        magasin.updateQuality(); // 1 jour

        assertEquals(2, item.sellIn);  // 3 -> 2
        assertEquals(13, item.quality); // 10 -> 13 (+3)
    }
    @Test
    void passVip_neverAboveFifty() {
        Item item = new Item("Pass VIP Concert", 8, 49);
        Item[] items = new Item[]{ item };
        Magasin magasin = new Magasin(items);

        magasin.updateQuality(); // 1 jour

        assertEquals(7, item.sellIn);
        assertEquals(50, item.quality); // pas 51
    }
    @Test
    void passVip_sellinover() {
        Item item = new Item("Pass VIP Concert", 0, 10);
        Item[] items = new Item[]{ item };
        Magasin magasin = new Magasin(items);

        magasin.updateQuality(); // 1 jour

        assertEquals(-1, item.sellIn);  // 0 -> -1
        assertEquals(0, item.quality); // 10 -> 0
    }
    //Kryptonite
    @Test
    void kryptonite_neverChanges1() {
        Item item = new Item("Kryptonite", 10, 80);
        Item[] items = new Item[]{ item };
        Magasin magasin = new Magasin(items);

        magasin.updateQuality();

        assertEquals(10, item.sellIn);  // ne bouge pas
        assertEquals(80, item.quality); // ne bouge pas
    }

    @Test
    void kryptonite_neverChanges2() {
        Item item = new Item("Kryptonite", 50, 80);
        Item[] items = new Item[]{ item };
        Magasin magasin = new Magasin(items);

        magasin.updateQuality();

        assertEquals(50, item.sellIn);  // ne bouge pas
        assertEquals(80, item.quality); // ne bouge pas
    }
}