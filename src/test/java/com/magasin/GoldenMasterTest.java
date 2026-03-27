package com.magasin;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GoldenMasterTest {

    @Test
    void goldenMaster_updateQuality_outputIsStable() throws IOException {
        // 1. liste items normaux
        Item[] items = new Item[] {
                new Item("baguette", 5, 10),
                new Item("Comté", 5, 10),
                new Item("Pass VIP Concert", 15, 20),
                new Item("Pass VIP Concert", 10, 20),
                new Item("Pass VIP Concert", 5, 20),
                new Item("Kryptonite", 0, 80)
        };
        Magasin magasin = new Magasin(items);

        // 2. Simuler plusieurs jours
        StringBuilder sb = new StringBuilder();
        for (int day = 0; day < 30; day++) {
            sb.append("-------- day ").append(day).append(" --------\n");
            for (Item item : items) {
                sb.append(item.name)
                        .append(", ")
                        .append(item.sellIn)
                        .append(", ")
                        .append(item.quality)
                        .append("\n");
            }
            magasin.updateQuality();
        }
        String actualOutput = sb.toString();

        // 3. Charger le fichier golden master
        Path goldenPath = Path.of("src/test/resources/golden_master.txt");
        if (!Files.exists(goldenPath)) {
            // première exécution : on crée le fichier de référence
            Files.createDirectories(goldenPath.getParent());
            Files.writeString(goldenPath, actualOutput);
            // on considère le test OK pour cette première fois
            return;
        }

        String expectedOutput = Files.readString(goldenPath);

        // 4. Comparer
        assertEquals(expectedOutput, actualOutput);
    }
}